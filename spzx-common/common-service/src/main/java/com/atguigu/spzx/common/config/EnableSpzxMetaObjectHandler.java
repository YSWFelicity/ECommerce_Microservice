package com.atguigu.spzx.common.config;

import org.springframework.context.annotation.Import;

import java.lang.annotation.*;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(SpzxMetaObjectHandler.class) //使用注解值时， 将自动填充处理器引入到容器中
public @interface EnableSpzxMetaObjectHandler {
}
