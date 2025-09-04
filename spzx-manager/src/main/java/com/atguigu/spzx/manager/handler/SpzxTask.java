package com.atguigu.spzx.manager.handler;

import com.atguigu.spzx.manager.service.OrderStatisticsService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.joda.time.DateTime;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class SpzxTask {
    @Resource
    OrderStatisticsService orderStatisticsService;
    //cron表达式 由7位组成：  秒 分 时 日 月 周 年  一般最后一位使用?  其他的都可以使用*号
    //springTask支持6位的表达式
//    @Scheduled(cron = "5,10,0/7 * * * * ?")
//    public void generateOrderSatistics(){
//        log.info("定时任务执行了:{}" , new DateTime().toString("yyyy-MM-dd HH:mm:ss"));
//    }
    @Scheduled(cron = "0 0 2 * * ?")
    public void generateOrderSatistics(){
//        log.info("定时任务执行了:{}" , new DateTime().toString("yyyy-MM-dd HH:mm:ss"));
        String lastDate = new DateTime().minusDays(1).toString("yyyy-MM-dd");
        orderStatisticsService.generateOrderStatistics(lastDate);
        log.info("定时任务执行了:{}" , new DateTime().toString("yyyy-MM-dd HH:mm:ss"));
    }
}
