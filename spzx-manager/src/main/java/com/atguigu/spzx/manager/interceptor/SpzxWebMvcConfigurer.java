package com.atguigu.spzx.manager.interceptor;

import com.atguigu.spzx.manager.config.LoginAuthConfig;
import jakarta.annotation.Resource;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/*
@Configuration
public class SpzxWebMvcConfigurer implements WebMvcConfigurer {

    @Resource
    LoginAuthInterceptor loginAuthInterceptor;
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loginAuthInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns("/admin/system/index/login",
                                    "/admin/system/index/generateCodeImg",
                                    "/doc.html",
                                    "/webjars/**",
                                    "/favicon.ico",
                                    "v3/api-docs/**");
    }
}
*/
//注册拦截器
@Configuration
@EnableConfigurationProperties(value = LoginAuthConfig.class)
public class SpzxWebMvcConfigurer implements WebMvcConfigurer {
    @Resource
    LoginAuthInterceptor loginAuthInterceptor;
    @Resource
    LoginAuthConfig loginAuthConfig;

    //跨域的同一配置
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/admin/**")
                .allowCredentials(true)
                .allowedOriginPatterns("*")
                .allowedMethods("*")
                .allowedHeaders("*")
                ;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry
                //配置拦截器
                .addInterceptor(loginAuthInterceptor)
                // 拦截器拦截的路径规则
                .addPathPatterns("/**")
                // 拦截器放行路径规则集合
                .excludePathPatterns(loginAuthConfig.getWhiteUrls());
    }
}
