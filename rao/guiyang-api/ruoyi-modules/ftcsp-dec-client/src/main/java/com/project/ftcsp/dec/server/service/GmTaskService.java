package com.project.ftcsp.dec.server.service;

import com.project.ftcsp.dec.server.config.TaskInitConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/22 10:38
 * @Description: TODO
 * @Version 1.0
 *
 * 当前方法由于init 1 不执行,所以没有做多client—model适配
 *
 ***/
@Service
public class GmTaskService {

    private final static Logger logger = LoggerFactory.getLogger(GmTaskService.class);

    //    private final GmTaskMapper gmTaskMapper;
//    private final DecGmTaskServiceImpl decGmTaskServiceImpl;
    private final TaskInitConfig taskInitConfig;

    public GmTaskService(TaskInitConfig taskInitConfig) {
//        this.gmTaskMapper = gmTaskMapper;
//        this.decGmTaskServiceImpl = decGmTaskServiceImpl;
        this.taskInitConfig = taskInitConfig;
    }


    public void task() {
        String taskInit = taskInitConfig.getTaskInit();
        if (!"1".equals(taskInit)) {
            return;
        }
       /* doFunctionList();
        doTableList();*/
    }

  /*  private void doTableList() {
        List<GmTaskEntity> gmTaskEntities = decGmTaskServiceImpl.selectStatus0();
        if (CollectionUtils.isEmpty(gmTaskEntities)) {
            return;
        }
        for (GmTaskEntity gmTaskEntity : gmTaskEntities) {
            doPut(gmTaskEntity);
            gmTaskEntity.setPutStatus(1);
            gmTaskEntity.setPutDate(DateUtil.getCurrentDate());
            decGmTaskServiceImpl.updateById(gmTaskEntity);
        }
    }

    private void doFunctionList() {
        List<GmTaskEntity> taskList = getTaskList();
        taskList.forEach(this::doPut);
    }

    public static final String URL = "http://www.trade-master.cn/api/tcc-api/datasync/clientDec";

    private void doPut(GmTaskEntity item) {
        String s = HttpClientUtil.doPostJsonHttps(URL, null, JSON.toJSONString(item));
        logger.info("添加任务-{},结果={}", item.toString(), s);
    }*/

/*    private List<GmTaskEntity> getTaskList() {
        List<GmTaskEntity> gmTaskEntities = new ArrayList<>();
        try {
            gmTaskEntities = gmTaskMapper.selectToDo();
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("当前数据库没有完成函数表单函数f_get_seqNo的处理,不可完成任务。");
            return gmTaskEntities;
        }
        logger.info("获取到的任务-{}", gmTaskEntities.size());
        return gmTaskEntities;
    }*/


}
