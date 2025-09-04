package com.atguigu.spzx.model.entity.product;

import com.atguigu.spzx.model.base.BaseEntity;
import lombok.Data;

@Data
public class Brand extends BaseEntity {
    private String name;
    private String logo;
}