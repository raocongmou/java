package org.dromara.system.modules.exchange.rate.service;


import cn.hutool.core.date.LocalDateTimeUtil;
import lombok.extern.slf4j.Slf4j;
import org.dromara.system.modules.exchange.rate.domain.BaseExchangeRateDto;
import org.dromara.system.modules.exchange.rate.mapper.ExchangeRateMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@Service
@Slf4j
public class ExchangeRateSyncService {

    @Resource
    private ExchangeRateMapper exchangeRateMapper;

    @Value("${exchange.rate.history.sync:false}")
    Boolean syncHistory;

    /**
     * 初始化检查 汇率表是否为空,为空则开始同步数据,不为空则同步当天数据
     */
    @PostConstruct
    public void init() {
        log.info("------初始化检查 汇率表是否为空,为空则开始同步数据,不为空则同步当天数据,检查任务开始------");
        String date;
        if(!syncHistory &&  countRateNums()>0){
            // 汇率表有数据,不同步历史数据
            date = buildQueryTodayParam();
        }else{
            date= null;
        }

        List<BaseExchangeRateDto> rateDtos = this.queryList(date);
        if(CollectionUtils.isEmpty(rateDtos)){
            log.warn("------初始化检查,未更新到汇率数据 ,任务结束------");
            return  ;
        }
        // 更新数据
        updateOrInsertRateDto(rateDtos);
        log.info("------初始化检查,检查任务结束 ------");
    }

    private void updateOrInsertRateDto(List<BaseExchangeRateDto> rateDtos){
        AtomicInteger update = new AtomicInteger();
        AtomicInteger insert = new AtomicInteger();
        rateDtos.parallelStream().forEach(
            rateDto -> {
                if(exchangeRateMapper.countById(rateDto.getId())>0){
                    exchangeRateMapper.updateRate(rateDto);
                    update.getAndIncrement();
                }else{
                    exchangeRateMapper.insertRate(rateDto);
                    insert.getAndIncrement();
                }
            }
        );

        log.info("同步汇率结果: 更新 {} 条数据,插入 {} 条数据",update,insert);


    }


    private List<BaseExchangeRateDto> queryList(String date) {
        return exchangeRateMapper.queryList(date);
    }

    private Long countRateNums(){
        return exchangeRateMapper.countRateNums();
    }



    /**
     * 从SqlServer 中 同步汇率表数据 9点 35 10点35 分别同步两次
     */
    @Scheduled(cron = "0 35 09-10 * * ?")
    public void syncExchangeRate() {

        // 读取 当日数据
        String date = buildQueryTodayParam();
        List<BaseExchangeRateDto> rateDtos = exchangeRateMapper.queryList(date);

        // 更新到表中
        updateOrInsertRateDto(rateDtos);


    }

    private static String buildQueryTodayParam() {
        LocalDate now = LocalDate.now();
        return LocalDateTimeUtil.format(now, "yyyy-MM-dd");
    }


}
