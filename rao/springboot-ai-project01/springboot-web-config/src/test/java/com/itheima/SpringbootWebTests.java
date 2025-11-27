package com.itheima;

import cn.hutool.core.io.FileUtil;
import com.google.gson.Gson;
import com.itheima.pojo.Result;
import com.itheima.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import java.io.File;

@SpringBootTest
@Slf4j
class SpringbootWebTests {

    @Autowired
    private ApplicationContext applicationContext; // IOC 容器

    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    @Autowired
    private Gson gson;

    @Test
    public void gsonTest() {
        System.out.println(gson.toJson(Result.success("hello gson!")));
    }

    @Test
    public void scopeTest() {
        for (int i = 0; i < 100; i++) {
            Object bean = applicationContext.getBean("deptController");
            log.info("bean: {}", bean);
        }
    }

    @Test
    public void customBeanTest() throws Exception {
        File file = new File("E:\\java\\java学习文档\\素材\\image\\win.png");
        String url = aliyunOSSOperator.upload(FileUtil.readBytes(file), "win.png");
        log.info("url: {}", url);
    }
}
