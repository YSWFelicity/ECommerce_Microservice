package com.atguigu.spzx.model.dto.sys;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(name = "登录参数数据模型")
@Data
//前端到后端
public class LoginDTO {
    //swagger注解 只会在生成swagger的接口文档时起作用
    @Schema(name = "账号", requiredMode = Schema.RequiredMode.REQUIRED)
    private String userName;
    private String password;
    private String code;
    private String codeKey;
}


