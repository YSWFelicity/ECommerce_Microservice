package com.atguigu.spzx.model.dto.api;

import lombok.Data;

@Data
public class ApiUserRegisterDTO {
    private String username;

    /**
     * 密码
     */
    private String password;

    /**
     * 昵称
     */
    private String nickName;

    private String code;
}
