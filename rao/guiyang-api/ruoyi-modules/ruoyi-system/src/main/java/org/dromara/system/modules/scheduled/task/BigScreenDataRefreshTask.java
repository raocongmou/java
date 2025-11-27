package org.dromara.system.modules.scheduled.task;


import lombok.extern.slf4j.Slf4j;
import org.dromara.system.modules.scheduled.task.mapper.BigScreenDataRefreshMapper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Slf4j
public class BigScreenDataRefreshTask {


    private BigScreenDataRefreshMapper bigScreenDataRefreshMapper;


    public BigScreenDataRefreshTask(BigScreenDataRefreshMapper bigScreenDataRefreshMapper) {
        this.bigScreenDataRefreshMapper = bigScreenDataRefreshMapper;
    }


    @Scheduled(cron = "0 0/2 * * * ?")
    public void refresh() {
        log.info("开始刷新大屏数据,开始时间 {}", LocalDateTime.now());
        bigScreenDataRefreshMapper.refresh();
        log.info("结束刷新大屏数据,结束时间 {}", LocalDateTime.now());
    }


}
