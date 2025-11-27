package org.dromara.system;

import cn.hutool.extra.spring.EnableSpringUtil;
import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.dromara.x.file.storage.spring.EnableFileStorage;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.metrics.buffering.BufferingApplicationStartup;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 系统模块
 *
 * @author ruoyi
 */
@EnableDubbo
@SpringBootApplication
@ComponentScan(basePackages = {"org.dromara.common.xdocreport", "org.dromara.system","com.project"})
@EnableSpringUtil
@EnableScheduling
@EnableFileStorage
@MapperScan("com.project.ftcsp.dec.server.mapper")
public class RuoYiSystemApplication {
    public static void main(String[] args) {
//        System.setProperty("DUBBO_IP_TO_REGISTRY", "192.168.0.102:8848");
        SpringApplication application = new SpringApplication(RuoYiSystemApplication.class);
        application.setApplicationStartup(new BufferingApplicationStartup(2048));
        application.run(args);
        System.out.println("(♥◠‿◠)ﾉﾞ  系统模块启动成功   ლ(´ڡ`ლ)ﾞ  ");
    }
}
