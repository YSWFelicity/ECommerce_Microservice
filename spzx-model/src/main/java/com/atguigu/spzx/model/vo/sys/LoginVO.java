package com.atguigu.spzx.model.vo.sys;

import lombok.Data;

@Data
//后端到前端
public class LoginVO {
    private String token;
    //页面需要使用的数据
    private String refresh_token;
}
