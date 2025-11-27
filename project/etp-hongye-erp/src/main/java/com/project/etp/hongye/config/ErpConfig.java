package com.project.etp.hongye.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/4 10:15
 * @Description: TODO
 * @Version 1.0
 ***/
@RefreshScope
@Configuration
public class ErpConfig {
    @Value("${erp.attache.file:/user/erp-attach-file}")
    private String fileRoot;

    public String getFileRoot() {
        return fileRoot;
    }
}
