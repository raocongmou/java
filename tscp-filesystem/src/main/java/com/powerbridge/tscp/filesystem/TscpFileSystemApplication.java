package com.powerbridge.tscp.filesystem;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

//@EnableEurekaClient
@EnableDiscoveryClient
@EnableEurekaClient
@EnableSwagger2
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
// @SpringBootApplication
@EnableTransactionManagement
public class TscpFileSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(TscpFileSystemApplication.class, args);
    }
    
    

}
