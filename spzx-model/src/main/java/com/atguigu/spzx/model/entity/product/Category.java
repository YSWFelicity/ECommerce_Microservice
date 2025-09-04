package com.atguigu.spzx.model.entity.product;

import java.util.Date;
import java.util.List;

import com.atguigu.spzx.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

@Data
public class Category extends BaseEntity {

    /**
     * 分类名称
     */
    private String name;

    /**
     *
     */
    private String imageUrl;

    /**
     * 父分类id
     */
    private Long parentId;

    /**
     * 是否显示[0-不显示，1显示]
     */
    private Integer status;

    /**
     * 排序
     */
    private Integer orderNum;
    /**
     * 扩展属性：前端用来判断 当前分类是否有下一级
     */
    //数据库中没有的字段 mp一定要排除
    @TableField(exist = false)
    private Boolean hasChildren;

    @TableField(exist = false)
    private List<Category> children;

}