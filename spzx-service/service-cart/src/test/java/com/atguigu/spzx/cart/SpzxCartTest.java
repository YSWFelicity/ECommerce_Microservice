package com.atguigu.spzx.cart;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.BoundHashOperations;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
public class SpzxCartTest {
    //hash结构的使用
    @Resource
    RedisTemplate redisTemplate;
    @Test
    void test1(){
        // key property  val
        //泛型： 1-键的类型  2-hash属性的类型  3-hash值的类型
        //cart表示 键获取到的一个hash结构(类似java中的map对象)
        BoundHashOperations<String,String,Object> cart = redisTemplate
                .boundHashOps("cart:1002");

        System.out.println("k-v对的数量："+cart.size());
        cart.put("skuId:1" , "{skuId:1 , title:'华为手机' ,num: 3}");
        cart.put("skuId:2" , "{skuId:3 , title:'华为手机2' ,num: 1}");
        System.out.println("k-v对的数量："+cart.size());

        Object o = cart.get("skuId:1");
        cart.keys().forEach(key->{
            System.out.println("键："+key);
        });

        cart.values().forEach(val->{
            System.out.println("值："+ val);
        });
    }
}
