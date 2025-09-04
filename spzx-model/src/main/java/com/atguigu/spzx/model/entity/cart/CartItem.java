package com.atguigu.spzx.model.entity.cart;

import com.atguigu.spzx.model.base.BaseEntity;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartItem extends BaseEntity {
    private Long userId;//": 0,
    private Long skuId;//": 0,
    private BigDecimal cartPrice;//": 0,
    private Integer skuNum;//": 0,
    private String imgUrl;//": "string",
    private String skuName;//": "string",
    // isXxx属性的值如果是boolean类型，一般是true或者false  如果是Boolean类型 默认值是null
    private Integer isChecked;//": 0
}
