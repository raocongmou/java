package com.project.ftcsp.dec.server.config;

import cn.hutool.core.util.HexUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import com.project.ftcsp.dec.server.utils.EncryptUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class SecurityRequestInterceptor implements ClientHttpRequestInterceptor {


    private static final String PUBLIC_KEY_NAME = "app.publicKey";
    private static final String PIRVATE_KEY_NAME = "app.privateKey";


    @Override
    public ClientHttpResponse intercept(
        HttpRequest request, byte[] body, ClientHttpRequestExecution execution) throws IOException {

        if (HttpMethod.PUT.matches(request.getMethod().toString()) || HttpMethod.POST.matches(request.getMethod().toString())) {

            Environment bean = SpringUtils.getBean(Environment.class);
            String publicKey = bean.getProperty(PUBLIC_KEY_NAME);

            // 1、生成sm4加密所需密钥
//            String random = RandomUtil.randomString(16);
            //
            byte[] sm4Key = RandomUtil.randomBytes(16);
//            byte[] keyBytes = SmUtil.sm4().getSecretKey().getEncoded();
            String encodeHexStr = HexUtil.encodeHexStr(sm4Key);

            /*System.out.println("随机数：" + random);
            byte[] encoded = random.getBytes();
            System.out.println("字节数组:" + Arrays.toString( encoded));*/
//            String encodeHexStr = HexUtil.encodeHexStr(encoded);
            System.out.println("密钥：" + encodeHexStr);
            String baseStr = Base64.getEncoder().encodeToString(encodeHexStr.getBytes());
            System.out.println("密钥base64：" + baseStr);

            // 2、对密钥进行加密,使用非对称加密sm2 算法
            String encryptHeader = EncryptUtils.encryptBySm2(baseStr, publicKey);
            System.out.println("密钥加密：" + encryptHeader);
            // 3、对请求体进行加密
            String encryptBody = EncryptUtils.encryptBySm4(StrUtil.str( body, StandardCharsets.UTF_8), sm4Key);
            System.out.println("请求体加密：" + encryptBody);
            // 将加密后的密钥放入请求头中,"encrypt-key" 为固定写法,框架默认加密默认请求头
            // 将加密后的密钥放入请求头中
            HttpHeaders headers = request.getHeaders();
            headers.add("encrypt-key", encryptHeader);

            // 更新Content-Length，避免服务器截断
            headers.setContentLength(encryptBody.getBytes(StandardCharsets.UTF_8).length);
            // 指定内容类型和编码
            headers.setContentType(org.springframework.http.MediaType.APPLICATION_JSON_UTF8);

            // 执行请求，使用UTF-8编码转换字符串为字节数组
            return execution.execute(request, encryptBody.getBytes(StandardCharsets.UTF_8));
        } else {
            // 4. 执行请求 ,get 无需加密直接拿跳过
            return execution.execute(request, body);
        }


    }





}
