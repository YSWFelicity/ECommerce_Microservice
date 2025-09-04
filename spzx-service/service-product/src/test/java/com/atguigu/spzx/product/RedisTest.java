package com.atguigu.spzx.product;

import com.atguigu.spzx.model.entity.product.Category;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
public class RedisTest {
    @Resource
    RedisTemplate redisTemplate;
    /*
    * redisTemplate支持配置自动序列化器
    *   可以在写数据前 将数据序列化： 将对象转为json字符串（同时保存对象的类型）
    *   读数据后 自动反序列化： 将json字符串还原为对象（json字符串中需要携带原来对象的类型）
    * */

    @Test
    void test1(){
        Category category = new Category();
        category.setName("hehe");
        category.setOrderNum(1);
        redisTemplate.opsForValue().set("test1", category);
    }

    @Test
    void test2(){
        Object o = redisTemplate.opsForValue().get("test1");
        System.out.println(o);
        System.out.println(o.getClass().getName());
    }
}
