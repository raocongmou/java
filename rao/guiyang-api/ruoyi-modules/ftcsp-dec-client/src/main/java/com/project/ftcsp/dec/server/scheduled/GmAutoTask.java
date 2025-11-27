package com.project.ftcsp.dec.server.scheduled;

import com.project.ftcsp.dec.server.service.GmTaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.SchedulingConfigurer;
import org.springframework.scheduling.config.ScheduledTaskRegistrar;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Component;


/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/22 10:31
 * @Description: TODO
 * @Version 1.0
 ***/
@Component
@Configuration
public class GmAutoTask implements SchedulingConfigurer {

    private final static Logger logger = LoggerFactory.getLogger(GmAutoTask.class);

    private final GmTaskService gmTaskService;

    public GmAutoTask(GmTaskService gmTaskService) {
        this.gmTaskService = gmTaskService;
    }

    /**
     * 每天的 00:01:02 秒的时候 加这个任务
     *
     * @param taskRegistrar
     */
    @Override
    public void configureTasks(ScheduledTaskRegistrar taskRegistrar) {
        taskRegistrar.addTriggerTask(() -> doTask(),
                triggerContext -> new CronTrigger("02 01 11 * * ?").nextExecutionTime(triggerContext).toInstant());
    }

    private void doTask() {
        gmTaskService.task();
    }
}
