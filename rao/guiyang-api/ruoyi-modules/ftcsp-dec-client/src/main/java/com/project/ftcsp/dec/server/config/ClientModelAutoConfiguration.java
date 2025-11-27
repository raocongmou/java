package com.project.ftcsp.dec.server.config;


import com.baomidou.mybatisplus.autoconfigure.MybatisPlusAutoConfiguration;
import jakarta.annotation.PostConstruct;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.HttpClients;
import org.mybatis.spring.mapper.MapperScannerConfigurer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import java.io.IOException;

// 当client.model为true时加载此配置
@Configuration
@ConditionalOnProperty(name = "client.model", havingValue = "true")
// 导入数据库和MyBatis-Plus的自动配置类
@Import({DataSourceAutoConfiguration.class, MybatisPlusAutoConfiguration.class})
public class ClientModelAutoConfiguration {


    @Value("${dec.server.http.url}")
    private String serverUrl;

    /**
     * 配置 Mapper 接口扫描
     */
    @Bean
    public MapperScannerConfigurer mapperScannerConfigurer() {
        MapperScannerConfigurer scanner = new MapperScannerConfigurer();
        // 设置扫描的 Mapper 接口包路径
        scanner.setBasePackage("com.project.ftcsp.dec.server.mapper");
        // 如果需要指定 SqlSessionFactory，可进一步配置
        // scanner.setSqlSessionFactoryBeanName("sqlSessionFactory");
        return scanner;
    }


    @PostConstruct
    public void initCheckRemoteServerHealth(){
        HttpGet httpGet = new HttpGet(serverUrl + "healthCheck");

        try {
            CloseableHttpResponse response = HttpClients.createDefault().execute(httpGet);
            if(response.getStatusLine().getStatusCode()==200){
                throw new RuntimeException("远程服务异常");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
