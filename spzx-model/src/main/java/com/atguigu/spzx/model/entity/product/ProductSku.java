package com.atguigu.spzx.model.entity.product;

import java.math.BigDecimal;
import java.util.Date;

import com.atguigu.spzx.model.base.BaseEntity;
import com.fasterxml.jackson.databind.ser.Serializers;
import lombok.Data;

@Data
public class ProductSku extends BaseEntity {

    /**
     * 商品编号
     */
    private String skuCode;

    /**
     *
     */
    private String skuName;

    /**
     * 商品ID
     */
    private Long productId;

    /**
     * 缩略图路径
     */
    private String thumbImg;

    /**
     * 售价
     */
    private BigDecimal salePrice;

    /**
     * 市场价
     */
    private BigDecimal marketPrice;

    /**
     * 成本价
     */
    private BigDecimal costPrice;

    /**
     * 库存数
     */
    private Integer stockNum;

    /**
     * 销量
     */
    private Integer saleNum;

    /**
     * sku规格信息json
     */
    private String skuSpec;

    /**
     * 重量
     */
    private BigDecimal weight;

    /**
     * 体积
     */
    private BigDecimal volume;

    /**
     * 线上状态：0-初始值，1-上架，-1-自主下架
     */
    private Integer status;

}

