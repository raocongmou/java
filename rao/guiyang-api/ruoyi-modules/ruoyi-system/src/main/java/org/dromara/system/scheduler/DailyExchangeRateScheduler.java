package org.dromara.system.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.system.service.IAcctExchangerateService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * @author hudongdong
 * @version 1.0
 * @date 2025/5/23
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DailyExchangeRateScheduler {

    private final IAcctExchangerateService acctExchangerateService;

    // 每分钟检查一次是否需要执行任务
    @Scheduled(cron = "0 * * * * ?")
    public void checkAndExecuteTask() {
        LocalDateTime now = LocalDateTime.now();
        LocalTime currentTime = now.toLocalTime();
        DayOfWeek dayOfWeek = now.getDayOfWeek();

        boolean flag = acctExchangerateService.queryTodayCount();

        // 检查今日是否已执行
        if (flag) {
            return;
        }

        // 判断是否为工作日（周一至周五）
        boolean isWeekday = dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY;

        // 工作日检查时间是否在9:31之后，休息日检查是否在10:31之后
        boolean isValidTime = (isWeekday && currentTime.isAfter(LocalTime.of(9, 31))) ||
            (!isWeekday && currentTime.isAfter(LocalTime.of(10, 31)));

        if (isValidTime) {
            try {
                // 执行业务逻辑（获取并保存汇率）
                boolean result = acctExchangerateService.refeash();
                log.info("汇率执行完毕,执行结果:{},执行时间:{}", result, LocalDateTime.now());

            } catch (Exception e) {
                log.info("今日汇率同步任务已执行失败，错误原因{}", e.getMessage());
            }
        }
    }


}
