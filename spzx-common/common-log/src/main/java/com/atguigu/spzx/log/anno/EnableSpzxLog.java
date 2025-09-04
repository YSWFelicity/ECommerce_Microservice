package com.atguigu.spzx.log.anno;

import com.atguigu.spzx.log.aspect.SpzxLogAspect;
import com.atguigu.spzx.log.service.impl.SysOperLogServiceImpl;
import org.springframework.context.annotation.Import;
import org.springframework.scheduling.annotation.EnableAsync;

import java.lang.annotation.*;

@Documented
@Inherited
@Retention(RetentionPolicy.RUNTIME)
@Import({SysOperLogServiceImpl.class, SpzxLogAspect.class})
@EnableAsync //开启异步
@Target({ElementType.TYPE})
public @interface EnableSpzxLog {
}
