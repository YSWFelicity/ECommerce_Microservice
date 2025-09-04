package com.atguigu.spzx.product.controller;

import com.atguigu.spzx.model.entity.product.Category;
import com.atguigu.spzx.model.vo.common.R;
import com.atguigu.spzx.model.vo.common.Result;
import com.atguigu.spzx.product.service.CategoryService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/product/category")
public class CategoryController {
    @Resource
    CategoryService categoryService;
    @GetMapping("/findCategoryTree")
    public Result findCategoryTree(){
        List<Category> categoryTree = categoryService.getCategoryTree();
        return Result.ok().data(categoryTree);
    }
}
