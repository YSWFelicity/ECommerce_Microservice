package com.atguigu.spzx.model.dto.sys;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(name = "用户查询数据模型")
public class SysUserDTO {
    private String keyword;
    private String begin;
    private String end;
}
