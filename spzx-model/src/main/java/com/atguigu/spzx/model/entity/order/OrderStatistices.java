package com.atguigu.spzx.model.entity.order;

import com.atguigu.spzx.model.base.BaseEntity;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderStatistices extends BaseEntity {
    private String orderDate;
    private BigDecimal totalAmount;
    private Integer totalNum;
}