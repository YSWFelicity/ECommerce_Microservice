package com.atguigu.spzx.model.entity.sys;

import com.atguigu.spzx.model.base.BaseEntity;
import lombok.Data;

import java.util.List;

@Data
public class SysMenu extends BaseEntity {

    private Long parentId;
    private String title;
    private String component;
    private Integer sortValue;
    private Integer status;
    /*
    * 扩展属性: 当前菜单子菜单集合
    * */
    private List<SysMenu> children;
}
