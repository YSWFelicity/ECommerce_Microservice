package com.atguigu.spzx.product;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@MapperScan(basePackages = "com.atguigu.spzx.product.mapper")
@SpringBootApplication
public class SpzxProductApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpzxProductApplication.class, args);
    }
}
