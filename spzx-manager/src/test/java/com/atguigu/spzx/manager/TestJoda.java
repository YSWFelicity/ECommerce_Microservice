package com.atguigu.spzx.manager;

import org.joda.time.DateTime;
import org.junit.jupiter.api.Test;

import java.util.Date;

public class TestJoda {
    @Test
    void test1(){
        //1. 使用指定时间日期对象 格式化处理
        Date date = new Date();
        System.out.println(new DateTime(date).toString("yyyy-MM-dd HH"));
        //2. 默认使用当前事件创建是对象 格式化
        System.out.println(new DateTime().toString("yyyy-MM"));
        //3. 时间日期计算
        System.out.println(new DateTime().plusDays(31).toString("yyyy-MM-dd"));
        System.out.println(new DateTime().plusHours(48).toString("yyyy-MM-dd"));
        System.out.println(new DateTime().minusDays(20).toString("yyyy-MM-dd"));
        System.out.println(new DateTime().minusMinutes(50).toString("yyyy-MM-dd HH:mm"));
    }
}
