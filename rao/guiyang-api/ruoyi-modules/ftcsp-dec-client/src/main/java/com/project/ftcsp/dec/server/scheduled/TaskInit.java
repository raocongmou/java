package com.project.ftcsp.dec.server.scheduled;

import com.project.ftcsp.dec.server.config.TaskInitConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/4/26 19:07
 * @Description: TODO
 * @Version 1.0
 ***/

@Component
@Order(1)
public class TaskInit implements ApplicationRunner {

    private final static Logger logger = LoggerFactory.getLogger(TaskInit.class);

    //    private final GmTaskMapper gmTaskMapper;
    private final TaskInitConfig taskInitConfig;

    public TaskInit(TaskInitConfig taskInitConfig) {
//        this.gmTaskMapper = gmTaskMapper;
        this.taskInitConfig = taskInitConfig;
    }

    public static final String URL = "http://www.trade-master.cn/api/tcc-api/datasync/clientDec";

    @Override
    public void run(ApplicationArguments args) {
        String taskInit = taskInitConfig.getTaskInit();
        if (!"1".equals(taskInit)) {
            return;
        }
        logger.info(".....向后端中发送待处理关单列表,将会重新获取JSON文件");
        /*List<GmTaskEntity> gmTaskEntities = gmTaskMapper.selectToDo();
        if (CollectionUtils.isEmpty(gmTaskEntities)) {
            logger.info("没有发现需要处理的关单!");
            return;
        }
        logger.info("-------待处理的任务条数:{}", gmTaskEntities.size());
        for (GmTaskEntity gmTaskEntity : gmTaskEntities) {
            String s = HttpClientUtil.doPostJson(URL, null, JSON.toJSONString(gmTaskEntity));
            logger.info("添加任务-{},结果={}", gmTaskEntity.toString(), s);
        }*/
    }
}
