package com.atguigu.spzx.common.config;

import com.atguigu.spzx.common.handler.SpzxAuthInterceptor;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class SpzxWebMvcConfigurer implements WebMvcConfigurer {
    @Resource
    SpzxAuthInterceptor spzxAuthInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(spzxAuthInterceptor)
                .addPathPatterns("/api/**/auth/**");
    }
}
