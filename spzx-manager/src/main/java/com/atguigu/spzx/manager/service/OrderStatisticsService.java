package com.atguigu.spzx.manager.service;

import java.util.Map;

//订单统计分析业务
public interface OrderStatisticsService {
    //生成指定日期的订单统计数据保存
    void generateOrderStatistics(String date);

    Map<String, Object> list(String begin, String end);
}
