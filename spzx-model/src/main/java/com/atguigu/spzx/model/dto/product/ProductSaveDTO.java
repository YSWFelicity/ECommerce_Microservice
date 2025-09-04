package com.atguigu.spzx.model.dto.product;

import com.atguigu.spzx.model.entity.product.ProductSku;
import lombok.Data;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
public class ProductSaveDTO {

    private Long id;

    /**
     * 商品名称
     */
    private String name;

    /**
     * 品牌ID
     */
    private Long brandId;

    private Date createTime;

    /**
     * 一级分类id
     */
    private Long category1Id;

    /**
     * 二级分类id
     */
    private Long category2Id;

    /**
     * 三级分类id
     */
    private Long category3Id;

    /**
     * 计量单位
     */
    private String unitName;

    /**
     * 轮播图
     */
    private String sliderUrls;

    /**
     * 商品规格json
     */
    private String specValue;
    // 详情图
    private String detailsImageUrls;

    private List<ProductSku> productSkuList;

    //扩展参数：审批查询商品数据回显时需要查询品牌标题，1，2，3分类的标题
    private Map<String, Object> params = new HashMap<>();
}