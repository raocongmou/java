package com.project.ftcsp.dec.server.scheduled;

import com.project.ftcsp.dec.server.config.FileConfig;
import com.project.ftcsp.dec.server.service.DecJsonDecService;
import com.project.ftcsp.dec.server.service.DecJsonFtTxrnDecService;
import com.project.ftcsp.dec.server.service.DecJsonTxrnDecService;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.SchedulingConfigurer;
import org.springframework.scheduling.config.ScheduledTaskRegistrar;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Component;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 16:25
 * @Description: JSON 的自动任务
 * @Version 1.0
 ***/
@Component
@Configuration
public class JsonAutoTask implements SchedulingConfigurer {

    private final static Logger logger = LoggerFactory.getLogger(JsonAutoTask.class);
    /**
     * JSON 内容 退税报关单 前缀
     */
    private final static String JSON_TS_PREFIX = "TXRNDEC";

    /**
     * JSON 内容 美元离岸价 前缀
     */
    private final static String JSON_MYLAJ_PREFIX = "FT-TXRN-DEC";

    /**
     * JSON 内容 全关单处理 前缀
     */
    private final static String JSON_QGD_PREFIX = "DEC";

    private final FileConfig fileConfig;
    private final DecJsonDecService decJsonDecService;
    private final DecJsonFtTxrnDecService decJsonFtTxrnDecService;
    private final DecJsonTxrnDecService decJsonTxrnDecService;
//    private final DecFileServiceImpl decFileServiceImpl;

    public JsonAutoTask(FileConfig fileConfig,
                        DecJsonDecService decJsonDecService,
                        DecJsonFtTxrnDecService decJsonFtTxrnDecService,
                        DecJsonTxrnDecService decJsonTxrnDecService) {
        this.fileConfig = fileConfig;
        this.decJsonDecService = decJsonDecService;
        this.decJsonFtTxrnDecService = decJsonFtTxrnDecService;
        this.decJsonTxrnDecService = decJsonTxrnDecService;
//        this.decFileServiceImpl = decFileServiceImpl;
    }

    @Override
    public void configureTasks(ScheduledTaskRegistrar taskRegistrar) {
        taskRegistrar.addTriggerTask(() -> runTask(),
                triggerContext -> new CronTrigger("00 * * * * ?").nextExecutionTime(triggerContext).toInstant());


        taskRegistrar.addTriggerTask(() -> runFileTask(),
                triggerContext -> new CronTrigger("10 45 16 * * ?").nextExecutionTime(triggerContext).toInstant());
    }

    private void runFileTask() {
        Integer fileTaskLocal = fileConfig.getFileTaskLocal();
        if (fileTaskLocal == 0) {
            logger.info("不执行本地历史json文件的逻辑");
            return;
        }
        /*List<DecFileEntity> decFileEntities = decFileServiceImpl.selectTodo();
        if (CollectionUtils.isEmpty(decFileEntities)) {
            return;
        }
        for (DecFileEntity decFileEntity : decFileEntities) {
            String filePath = decFileEntity.getFilePath();
            decFileServiceImpl.updateFlag(decFileEntity);
            File file = new File(filePath);
            if (file.exists()) {
                handleFile(file);
            }
        }*/
    }

    private void runTask() {
        String jsonFileRoot = fileConfig.getJsonFileRoot();
        if (StringUtils.isEmpty(jsonFileRoot)) {
            return;
        }
        Path path = Paths.get(jsonFileRoot);
        File fileDic = path.toFile();
        //一分钟之前的数据
        final long currentTimeMillis = System.currentTimeMillis() - 60 * 1000;
        File[] fileList = fileDic.listFiles(file -> (file.isFile() && file.lastModified() < currentTimeMillis));
        if (fileList == null || (fileList.length) == 0) {
            logger.warn("解析的文件夹文件数量为0 ,解析任务不执行.-{}", jsonFileRoot);
            return;
        }
        //按时间排序
        Arrays.sort(fileList, (o1, o2) -> (o1.lastModified() - o2.lastModified() >= 0 ? 1 : -1));
        Integer resolverJsonFileSize = fileConfig.getResolverJsonFileSize();
        int size = Math.min(resolverJsonFileSize, fileList.length);
        logger.warn("本次处理json文件数={}", size);
        for (int i = 0; i < size; i++) {
            File file = fileList[i];
            try {
                handleFile(file);
            } catch (Exception e) {
                logger.error("处理JSON关单数据的时候发生了异常...{},{}", file.getAbsolutePath(), file.getName());
                logger.error(e.getMessage());
                e.printStackTrace();
            }
        }
        logger.warn("本次处理json文件数={}完成===================================", size);
    }

    private void handleFile(File file) {
        String jsonFileName = file.getName();
        String absolutePath = file.getAbsolutePath();
///     退税数据的处理
        if (jsonFileName.startsWith(JSON_TS_PREFIX)) {
            decJsonTxrnDecService.resolverFile(absolutePath);
///     全关单的处理
        } else if (jsonFileName.startsWith(JSON_QGD_PREFIX)) {
            decJsonDecService.resolverFile(absolutePath);
//      美元离岸价的处理
        } else if (jsonFileName.contains(JSON_MYLAJ_PREFIX)) {
            decJsonFtTxrnDecService.resolverFile(absolutePath);
        }
    }
}
