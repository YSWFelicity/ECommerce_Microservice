package com.atguigu.spzx.model.entity.sys;

import com.atguigu.spzx.model.base.BaseEntity;
import lombok.Data;

import java.util.Date;

@Data
public class SysUser extends BaseEntity {


        /**
         * 用户名
         */
        private String username;

        /**
         * 密码
         */
        private String password;

        /**
         * 姓名
         */
        private String name;

        /**
         * 手机
         */
        private String phone;

        /**
         * 头像
         */
        private String avatar;

        /**
         * 描述
         */
        private String description;

        /**
         * 状态（1：正常 0：停用）
         */
        private Integer status;


}
