package com.project.ftcsp.dec.server.config;


import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.support.config.FastJsonConfig;
import com.alibaba.fastjson.support.spring.FastJsonHttpMessageConverter;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManagerBuilder;
import org.apache.hc.client5.http.io.HttpClientConnectionManager;
import org.apache.hc.client5.http.ssl.NoopHostnameVerifier;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactory;
import org.apache.hc.client5.http.ssl.TrustAllStrategy;
import org.apache.hc.core5.ssl.SSLContextBuilder;
import org.apache.hc.core5.ssl.SSLContexts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.http.converter.json.GsonHttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestTemplate;

import javax.net.ssl.SSLContext;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

// 激活远程接口访问
@Configuration
@ConditionalOnProperty(name = "client.model", havingValue = "true")
public class DataTransferConfiguration {


    @Value("${client.ssl.path}")
    private String trustStore;

    @Value("spring.profile.active")
    private String profile;

    @Bean
    public RestTemplate customRestTemplate() throws Exception {
        RestTemplate restTemplate = new RestTemplate(requestFactory());

        // 添加签名和加密拦截器
        restTemplate.setInterceptors(Collections.singletonList(new SecurityRequestInterceptor()));

        // 设置超时时间
/*        HttpComponentsClientHttpRequestFactory httpRequestFactory = new HttpComponentsClientHttpRequestFactory();
        httpRequestFactory.setConnectionRequestTimeout(3000);
        httpRequestFactory.setConnectTimeout(3000);*/

        //换上fastjson
        List<HttpMessageConverter<?>> messageConverters = restTemplate.getMessageConverters();
        Iterator<HttpMessageConverter<?>> iterator = messageConverters.iterator();
        while (iterator.hasNext()) {
            HttpMessageConverter<?> converter = iterator.next();
            //原有的String是ISO-8859-1编码 去掉
            if (converter instanceof StringHttpMessageConverter) {
                iterator.remove();
            }
            //由于系统中默认有jackson 在转换json时自动会启用  但是我们不想使用它 可以直接移除
            if (converter instanceof GsonHttpMessageConverter || converter instanceof MappingJackson2HttpMessageConverter) {
                iterator.remove();
            }
        }
        messageConverters.add(new StringHttpMessageConverter(StandardCharsets.UTF_8));
        FastJsonHttpMessageConverter fastJsonHttpMessageConverter = new FastJsonHttpMessageConverter();
        FastJsonConfig fastJsonConfig = new FastJsonConfig();
        fastJsonConfig.setSerializerFeatures(
            SerializerFeature.WriteMapNullValue,
            SerializerFeature.WriteNullStringAsEmpty,
            SerializerFeature.WriteNullListAsEmpty,
            SerializerFeature.DisableCircularReferenceDetect);
        fastJsonHttpMessageConverter.setFastJsonConfig(fastJsonConfig);
        fastJsonHttpMessageConverter.setDefaultCharset(StandardCharsets.UTF_8);
        List<MediaType> supportedMediaTypes = getMediaTypes();
        fastJsonHttpMessageConverter.setSupportedMediaTypes(supportedMediaTypes);
        // 添加 FastJsonHttpMessageConverter，优先级高于默认的 MappingJackson2HttpMessageConverter，否则RestTemplate发送请求转换不会按@JSONField注解
        messageConverters.add(fastJsonHttpMessageConverter);
        return restTemplate;
    }

    private static List<MediaType> getMediaTypes() {
        List<MediaType> supportedMediaTypes = new ArrayList<>();
        supportedMediaTypes.add(MediaType.APPLICATION_JSON);
        supportedMediaTypes.add(MediaType.APPLICATION_JSON_UTF8);
        supportedMediaTypes.add(MediaType.APPLICATION_ATOM_XML);
        supportedMediaTypes.add(MediaType.APPLICATION_FORM_URLENCODED);
        supportedMediaTypes.add(MediaType.APPLICATION_OCTET_STREAM);
        supportedMediaTypes.add(MediaType.APPLICATION_PDF);
        supportedMediaTypes.add(MediaType.APPLICATION_RSS_XML);
        supportedMediaTypes.add(MediaType.APPLICATION_XHTML_XML);
        supportedMediaTypes.add(MediaType.APPLICATION_XML);
        supportedMediaTypes.add(MediaType.IMAGE_GIF);
        supportedMediaTypes.add(MediaType.IMAGE_JPEG);
        supportedMediaTypes.add(MediaType.IMAGE_PNG);
        supportedMediaTypes.add(MediaType.TEXT_EVENT_STREAM);
        supportedMediaTypes.add(MediaType.TEXT_HTML);
        supportedMediaTypes.add(MediaType.TEXT_MARKDOWN);
        supportedMediaTypes.add(MediaType.TEXT_PLAIN);
        supportedMediaTypes.add(MediaType.TEXT_XML);
        return supportedMediaTypes;
    }

    private ClientHttpRequestFactory requestFactory() throws Exception {



        SSLContext sslContext;
        SSLConnectionSocketFactory sslSocketFactory;
        if(!"prod".equals(profile) ){
            sslContext = SSLContextBuilder.create().loadTrustMaterial(TrustAllStrategy.INSTANCE).build();
            // NoopHostnameVerifier.INSTANCE 会禁用主机名验证 (不推荐用于生产环境)
            sslSocketFactory = new SSLConnectionSocketFactory(sslContext, NoopHostnameVerifier.INSTANCE);
        }else{

            KeyStore keyStore = getKeyStore();

            sslContext = SSLContexts.custom()
                // 加载自定义的 TrustStore  , 使用 null 表示使用 TrustStore 中的所有条目作为信任锚点
                .loadTrustMaterial(keyStore, null)
                // 如果需要信任自签名证书 (可选，根据你的 TrustStore 内容决定)
                // .loadTrustMaterial(keyStore, new TrustSelfSignedStrategy())
                .build();

            // 2. 创建 SSLConnectionSocketFactory
            // 可以选择性地配置支持的协议和密码套件，以及主机名验证器
            sslSocketFactory = new SSLConnectionSocketFactory(sslContext);
        }



        // 3. 创建连接管理器
        HttpClientConnectionManager connectionManager = PoolingHttpClientConnectionManagerBuilder.create()
            .setSSLSocketFactory(sslSocketFactory)
            .build();

        // 4. 创建 HttpClient
        CloseableHttpClient httpClient = HttpClients.custom()
            .setConnectionManager(connectionManager)
            // 可以添加其他 HttpClient 配置 (例如: 重试处理器, 请求/响应拦截器等)
            .evictExpiredConnections() // 定期驱逐过期连接
            .build();

        // 5. 创建使用自定义 HttpClient 的 RequestFactory
        return new HttpComponentsClientHttpRequestFactory(httpClient);


    }

    /**
     * 获取证书
     *
     * @return 证书
     * @throws CertificateException
     * @throws IOException
     * @throws KeyStoreException
     * @throws NoSuchAlgorithmException
     */
    private KeyStore getKeyStore() throws CertificateException, IOException, KeyStoreException, NoSuchAlgorithmException {
        // 加载PEM证书
        CertificateFactory cf = CertificateFactory.getInstance("X.509");
        X509Certificate certificate;
        try (FileInputStream fis = new FileInputStream(this.getClass().getClassLoader().getResource("").getPath()+trustStore)) {
            certificate = (X509Certificate) cf.generateCertificate(fis);
        }

        // 创建KeyStore并添加证书
        KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        keyStore.load(null, null);
        keyStore.setCertificateEntry("server-cert", certificate);
        return keyStore;
    }


}
