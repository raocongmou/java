package com.project.ftcsp.dec.server.service.base;

import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.exception.ServiceException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@ConditionalOnProperty(name = "client.model", havingValue = "true")
@Slf4j
public class BaseApiService {

    private final RestTemplate restTemplate;

    @Value("${dec.server.http.url}")
    private String BASE_URL;

    // 注入配置好的RestTemplate
    public BaseApiService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // 发送POST请求（自动加密body并添加签名）
    public void sendEncryptedPost(String url, String requestBody) {
        String res = restTemplate.postForObject(BASE_URL + url, requestBody, String.class);
        if (!"ok".equals(res)) {
            log.error("sendEncryptedPost error{} {} ", url, res);
            throw new ServiceException(res);
        }
    }


    // 发送GET请求
    public String sendGet(String url) {
        return restTemplate.getForObject(BASE_URL + url, String.class);
    }
}
