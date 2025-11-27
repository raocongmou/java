package com.project.ftcsp.dec.server.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 10:49
 * @Description: TODO
 * @Version 1.0
 ***/
@Configuration
@PropertySource("classpath:application.properties")
public class FileConfig {

    @Value("${file.backup.root}")
    private String backUpFileRoot;

    @Value("${file.json.root}")
    private String jsonFileRoot;

    @Value("${file.xml.root}")
    private String xmlFileRoot;

    @Value("${file.json.size:20}")
    private Integer resolverJsonFileSize;

    @Value("${file.content.save.in.db}")
    private Integer fileContentSaveInDb;

    @Value("${file.task.local}")
    private Integer fileTaskLocal;


    public String getBackUpFileRoot() {
        return backUpFileRoot;
    }

    public String getJsonFileRoot() {
        return jsonFileRoot;
    }

    public String getXmlFileRoot() {
        return xmlFileRoot;
    }

    public Integer getResolverJsonFileSize() {
        return resolverJsonFileSize;
    }

    public Integer getFileContentSaveInDb() {
        return fileContentSaveInDb;
    }

    public Integer getFileTaskLocal() {
        return fileTaskLocal;
    }
}
