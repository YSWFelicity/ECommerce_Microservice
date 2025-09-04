package com.atguigu.spzx.model.entity.product;

import com.atguigu.spzx.model.base.BaseEntity;
import lombok.Data;

@Data
public class CategoryBrand extends BaseEntity {
    private Long categoryId;
    private Long brandId;
}