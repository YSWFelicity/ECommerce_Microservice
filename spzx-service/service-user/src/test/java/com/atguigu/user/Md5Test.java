package com.atguigu.user;

import cn.hutool.core.util.RandomUtil;
import com.atguigu.spzx.common.config.SpzxRedisConfig;
import com.atguigu.spzx.model.entity.user.UserInfo;
import com.atguigu.spzx.user.SpzxUserApplication;
import com.atguigu.spzx.user.service.UserInfoService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.DigestUtils;

import java.util.Random;

@SpringBootTest(classes = SpzxUserApplication.class)
public class Md5Test {

    // @Resource
    // SpzxRedisConfig spzxRedisConfig;

    @Test
    void test1(){
//        System.out.println(spzxRedisConfig);
        //e10adc3949ba59abbe56e057f20f883e
        String pwd = "123456";
        String s = DigestUtils.md5DigestAsHex(pwd.getBytes());
        System.out.println(s);

        String salt = RandomUtil.randomString(6);
        String newPwd = DigestUtils.md5DigestAsHex(pwd.getBytes()) + salt;
        newPwd = DigestUtils.md5DigestAsHex(newPwd.getBytes());
        System.out.println(salt);
        System.out.println(newPwd);
    }

    @Resource
    UserInfoService userInfoService;
    @Test
    void test2(){
        UserInfo userInfo = new UserInfo();
        userInfo.setUsername("zhansan");
        userInfo.setPassword("123456");
        userInfo.setSalt("123456");
        userInfo.setPhone("1314123");
        userInfoService.save(userInfo);
    }
}
