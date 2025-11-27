package com.project.etp.hongye;

import com.ulisesbocchio.jasyptspringboot.annotation.EnableEncryptableProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/7/20 14:35
 * @Description: 弘业ERP 接口
 * @Version 1.0
 ***/

@EnableEncryptableProperties
@EnableFeignClients
@EnableCaching
@EnableDiscoveryClient
@SpringBootApplication(scanBasePackages = "com.project.etp.hongye")
public class ErpApplication {
    public static void main(String[] args) {
        SpringApplication.run(ErpApplication.class);
    }
}
