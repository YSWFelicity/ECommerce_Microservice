package com.atguigu.spzx.model.entity.product;

import com.atguigu.spzx.model.base.BaseEntity;
import lombok.Data;

@Data
public class ProductDetails extends BaseEntity {
    private Long productId;
    private String imageUrls;
}