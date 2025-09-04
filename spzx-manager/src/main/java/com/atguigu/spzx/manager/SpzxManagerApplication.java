package com.atguigu.spzx.manager;

import com.atguigu.spzx.log.anno.EnableSpzxLog;
import com.github.xiaoymin.knife4j.spring.annotations.EnableKnife4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableScheduling //启动定时任务
@EnableTransactionManagement //启用事务管理
@MapperScan(basePackages = "com.atguigu.spzx.*.mapper")
@EnableSpzxLog
public class SpzxManagerApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpzxManagerApplication.class,args);
    }
}
