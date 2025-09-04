package com.atguigu.spzx.model.vo.api.product;

import lombok.Data;

import java.util.List;

@Data
public class ProductSpecVO {
    private String key;
    private List<String> valueList;
}
