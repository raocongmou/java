package com.honghu.project.ftcsp.wechat;

import cn.hutool.extra.spring.EnableSpringUtil;



import org.dromara.common.core.utils.StringUtils;
import org.mybatis.spring.annotation.MapperScan;
import org.redisson.spring.starter.RedissonAutoConfigurationCustomizer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;


@EnableDiscoveryClient
@SpringBootApplication
@ComponentScan(basePackages = {"com.honghu.project.ftcsp.wechat", "org.dromara.system","com.tongweb.*.*"})
@MapperScan("com.honghu.project.ftcsp.wechat.mapper")
@EnableSpringUtil
@EnableScheduling
public class WechatApplication {
    public static void main(String[] args) {
        SpringApplication.run(WechatApplication.class, args);
    }

    @Bean
    public RedissonAutoConfigurationCustomizer redissonAutoConfigurationCustomizer() {
        return configuration -> {
            if (StringUtils.isEmpty(configuration.useSingleServer().getPassword())) {
                configuration.useSingleServer().setPassword(null);
            }
        };
    }
}
