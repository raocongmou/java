package com.project.ftcsp.dec.server.util;


import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;

public class SSLHttpClientUtil {

    /**
     * 使用JKS格式证书库创建SSLContext
     */
    public static SSLContext createSSLContextWithJKS(String keystorePath, String keystorePassword)
        throws Exception {

        // 加载JKS密钥库
        KeyStore keyStore = KeyStore.getInstance("JKS");
        return getSslContext(keystorePath, keystorePassword, keyStore);
    }


    /**
     * 使用PEM格式证书创建SSLContext
     */
    public static SSLContext createSSLContextWithPEM(String certPath) throws Exception {

        // 加载PEM证书
        CertificateFactory cf = CertificateFactory.getInstance("X.509");
        X509Certificate certificate;
        try (FileInputStream fis = new FileInputStream(certPath)) {
            certificate = (X509Certificate) cf.generateCertificate(fis);
        }

        // 创建KeyStore并添加证书
        KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        keyStore.load(null, null);
        keyStore.setCertificateEntry("server-cert", certificate);

        // 创建TrustManagerFactory
        TrustManagerFactory tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        tmf.init(keyStore);

        // 创建SSLContext
        SSLContext sslContext = SSLContext.getInstance("TLS");
        sslContext.init(null, tmf.getTrustManagers(), null);

        return sslContext;
    }

    /**
     * 使用PKCS12格式证书创建SSLContext
     */
    public static SSLContext createSSLContextWithPKCS12(String p12Path, String password) throws Exception {

        // 加载PKCS12密钥库
        KeyStore keyStore = KeyStore.getInstance("PKCS12");
        return getSslContext(p12Path, password, keyStore);
    }

    private static SSLContext getSslContext(String p12Path, String password, KeyStore keyStore) throws IOException, NoSuchAlgorithmException, CertificateException, KeyStoreException, KeyManagementException {
        try (FileInputStream fis = new FileInputStream(p12Path)) {
            keyStore.load(fis, password.toCharArray());
        }

        // 创建TrustManagerFactory
        TrustManagerFactory tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        tmf.init(keyStore);

        // 创建SSLContext
        SSLContext sslContext = SSLContext.getInstance("TLS");
        sslContext.init(null, tmf.getTrustManagers(), null);

        return sslContext;
    }

    /**
     * 发送HTTPS请求
     */
    public static String sendHttpsRequest(String url, SSLContext sslContext) throws Exception {

        // 创建HttpClient
        HttpClient client = HttpClient.newBuilder()
            .sslContext(sslContext)
            .build();

        // 创建HttpRequest
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .GET()
            .build();

        // 发送请求
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }

    /**
     * 绕过证书验证（仅用于测试环境）
     */
    public static SSLContext createUnsafeSSLContext() throws Exception {
        TrustManager[] trustAllCerts = new TrustManager[]{
            new X509TrustManager() {
                @Override
                public java.security.cert.X509Certificate[] getAcceptedIssuers() {
                    return null;
                }

                @Override
                public void checkClientTrusted(java.security.cert.X509Certificate[] certs, String authType) {
                }

                @Override
                public void checkServerTrusted(java.security.cert.X509Certificate[] certs, String authType) {
                }
            }
        };

        SSLContext sslContext = SSLContext.getInstance("TLS");
        sslContext.init(null, trustAllCerts, new java.security.SecureRandom());
        return sslContext;
    }


}
