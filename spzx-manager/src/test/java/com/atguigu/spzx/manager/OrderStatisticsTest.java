package com.atguigu.spzx.manager;

import com.atguigu.spzx.log.service.SysOperLogService;
import com.atguigu.spzx.manager.service.OrderStatisticsService;
import com.atguigu.spzx.model.entity.sys.SysOperLog;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;

@SpringBootTest //如果单元测试包和启动类所在的包不同
public class OrderStatisticsTest {

    @Resource
    OrderStatisticsService orderStatisticsService;
    @Resource
    SysOperLogService sysOperLogService;
    @Test
    void test2(){
        SysOperLog sysOperLog = new SysOperLog();
        sysOperLog.setTitle("ceshi");
        sysOperLog.setBusinessType("测试");
        sysOperLog.setMethod("com.atguigu.spzx.manager.OrderStatisticsTest.test2");
        sysOperLog.setRequestMethod("GET");
        sysOperLog.setOperatorType("MANAGE");
        sysOperLog.setOperName("庞局");
        sysOperLog.setOperUrl("http://127.0.0.1:8051/xxx");
        sysOperLog.setOperIp("192.168.1.1");
        sysOperLog.setOperParam(null);
        sysOperLog.setJsonResult(null);
        sysOperLog.setStatus(0);
        sysOperLog.setErrorMsg(null);
        sysOperLog.setOperTime(new Date());
        sysOperLogService.save(sysOperLog);
    }

    @Test
    void test(){
        orderStatisticsService.generateOrderStatistics("2023-07-10");
    }

    //使用定时任务 自动生成前一天的统计数据保存
}
