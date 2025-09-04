package com.atguigu.spzx.model.entity.sys;

import java.util.Date;

import com.atguigu.spzx.model.base.BaseEntity;
import lombok.Data;

@Data
public class SysRole extends BaseEntity {
    /**
     * 角色名称
     */
    private String roleName;

    /**
     * 角色编码
     */
    private String roleCode;

    /**
     * 描述
     */
    private String description;

    /*
    * 扩展字段: 该角色是否分配给用户
    * */
    private Boolean checked;

}

