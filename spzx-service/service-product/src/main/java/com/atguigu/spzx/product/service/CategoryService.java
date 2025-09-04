package com.atguigu.spzx.product.service;

import com.atguigu.spzx.model.entity.product.Category;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface CategoryService extends IService<Category> {
    //分类页面查询分类嵌套集合
    public List<Category> getCategoryTree();
}
