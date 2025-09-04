package com.atguigu.spzx.manager.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

//@Configuration
@Data
@ConfigurationProperties("spzx.auth") // 爆红表示没有将配置类注入到容器中
public class LoginAuthConfig {
    //白名单
    private List<String> whiteUrls;
}