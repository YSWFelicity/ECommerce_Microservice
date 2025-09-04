package com.atguigu.spzx.sms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

//排除数据库连接池的自动配置
@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
public class SpzxSmsApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpzxSmsApplication.class,args);
    }
}
