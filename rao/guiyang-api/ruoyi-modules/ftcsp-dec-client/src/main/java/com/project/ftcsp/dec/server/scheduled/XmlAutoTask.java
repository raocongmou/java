package com.project.ftcsp.dec.server.scheduled;

import com.project.ftcsp.dec.server.config.FileConfig;
import com.project.ftcsp.dec.server.service.DecXmlDecService;
import com.project.ftcsp.dec.server.service.DecXmlResultService;
import com.project.ftcsp.dec.server.util.FileUtil;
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
public class XmlAutoTask implements SchedulingConfigurer {

    private final static Logger logger = LoggerFactory.getLogger(XmlAutoTask.class);

    private final static String XML_DEC_RESULT_PREFIX = "DEC_RESULT";

    private final static String XML_DEC_MESSAGE_PREFIX = "DecMessage";

    private final static String XML_DEC_HEAD_PREFIX = "DecHead";


    private final FileConfig fileConfig;
    private final DecXmlDecService decXmlDecService;
    private final DecXmlResultService decXmlResultService;

    public XmlAutoTask(FileConfig fileConfig,
                       DecXmlDecService decXmlDecService,
                       DecXmlResultService decXmlResultService) {
        this.fileConfig = fileConfig;
        this.decXmlDecService = decXmlDecService;
        this.decXmlResultService = decXmlResultService;
    }

    @Override
    public void configureTasks(ScheduledTaskRegistrar taskRegistrar) {
        taskRegistrar.addTriggerTask(() -> runTask(),
                triggerContext -> new CronTrigger("30 * * * * ?").nextExecutionTime(triggerContext).toInstant());
    }

    private void runTask() {
        String xmlFileRoot = fileConfig.getXmlFileRoot();
        if (StringUtils.isEmpty(xmlFileRoot)) {
            return;
        }
        Path path = Paths.get(xmlFileRoot);
        File fileDic = path.toFile();
        //一分钟之前的数据
        final long currentTimeMillis = System.currentTimeMillis() - 60 * 1000;
        File[] fileList = fileDic.listFiles(file -> (file.isFile() && file.lastModified() < currentTimeMillis));
        if (fileList == null || (fileList.length) == 0) {
            logger.warn("解析的文件夹文件数量为0 ,解析任务不执行.-{}", xmlFileRoot);
            return;
        }
        //按时间排序
        Arrays.sort(fileList, (o1, o2) -> (o1.lastModified() - o2.lastModified() >= 0 ? 1 : -1));
        Integer resolverJsonFileSize = fileConfig.getResolverJsonFileSize();
        int size = Math.min(resolverJsonFileSize, fileList.length);
        logger.warn("本次处理xml文件数={}", size);
        for (int i = 0; i < size; i++) {
            File file = fileList[i];
            try {
                handleFile(file);
            } catch (Exception e) {
                logger.error("处理XML关单数据的时候发生了异常...{},{}", file.getAbsolutePath(), file.getName());
                logger.error(e.getMessage());
                e.printStackTrace();
            }
        }
        logger.warn("本次处理xml文件数={}完成===================================", size);
    }


    private void handleFile(File file) {
        String fileContent = FileUtil.file2String(file);

        if (fileContent.contains(XML_DEC_MESSAGE_PREFIX) &&
                fileContent.contains(XML_DEC_HEAD_PREFIX)) {
///      关单处理
            decXmlDecService.resolverFile(file.getAbsolutePath());
        } else if (fileContent.contains(XML_DEC_RESULT_PREFIX)) {
///      回执处理
            decXmlResultService.resolverFile(file.getAbsolutePath());
        }

    }
}
