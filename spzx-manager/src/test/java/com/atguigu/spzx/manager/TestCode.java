package com.atguigu.spzx.manager;

import cn.hutool.captcha.CaptchaUtil;
import cn.hutool.captcha.CircleCaptcha;
import org.junit.jupiter.api.Test;

//@SpringbootTest
public class TestCode {
    @Test
    public void testCode(){
        CircleCaptcha circleCaptcha = CaptchaUtil.createCircleCaptcha(200, 40, 4, 20);
        System.out.println(circleCaptcha.getCode());
        String imageBase64 = circleCaptcha.getImageBase64();
        System.out.println(imageBase64);

    }



}
