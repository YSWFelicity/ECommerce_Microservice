package com.atguigu.spzx.model.entity.product;

import com.atguigu.spzx.model.base.BaseEntity;
import lombok.Data;

@Data
public class ProductSpec extends BaseEntity {
    private String specName;
    private String specValue;
}
