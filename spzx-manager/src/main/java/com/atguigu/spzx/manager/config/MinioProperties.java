package com.atguigu.spzx.manager.config;

import lombok.Data;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@Data
@ConfigurationProperties(prefix = "spzx.minio")
public class MinioProperties implements InitializingBean {

    private String endpoint;
    private String accessKey;
    private String secretKey;
    private String bucket;

    //定义静态属性: 类加载时就会被初始化， 可以在容器给当前组件类属性值设置成功后，将成员属性值设置给静态属性
    public static String ENDPOINT;
    public static String ACCESS_KEY;
    public static String SECRET_KEY;
    public static String BUCKET;

    //容器在初始化当前组件类以后 自动调用该方法 springbean的生命周期方法
    @Override
    public void afterPropertiesSet() throws Exception {
        ENDPOINT = this.endpoint;
        ACCESS_KEY = this.accessKey;
        SECRET_KEY = this.secretKey;
        BUCKET = this.bucket;
    }
}
