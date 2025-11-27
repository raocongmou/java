package com.project.ftcsp.dec.server.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

/***
 * @Author: ftcsp-001
 * @Date: 2024/1/15 9:21
 * @Description: TODO
 * @Version 1.0
 ***/
@Configuration
@PropertySource("classpath:application.properties")
public class TaskInitConfig {
    @Value("${task.init}")
    private String taskInit;

    public String getTaskInit() {
        return taskInit;
    }


}
