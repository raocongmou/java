package org.honghu.stream;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.metrics.buffering.BufferingApplicationStartup;

/**
 * SpringBoot-RocketMQ 消息队列模块
 * @author xsx
 */
@SpringBootApplication(scanBasePackages = {"org.dromara", "org.honghu"})
public class HongHuMqApplication {

    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(HongHuMqApplication.class);
        application.setApplicationStartup(new BufferingApplicationStartup(2048));
        application.run(args);
        System.out.println("(♥◠‿◠)ﾉﾞ  鸿鹄MQ消息队列模块启动成功   ლ(´ڡ`ლ)ﾞ  ");
    }

}
