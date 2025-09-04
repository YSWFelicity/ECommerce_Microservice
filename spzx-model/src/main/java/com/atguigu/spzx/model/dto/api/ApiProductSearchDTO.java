package com.atguigu.spzx.model.dto.api;

import lombok.Data;

@Data
public class ApiProductSearchDTO {
    /**
     * 品牌id
     */
    private Long brandId;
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
     * 关键字
     */
    private String keyword;
    /**
     * 排序（综合排序:1 按照销量降序排列  价格升序:2    价格降序:3）
     */
    private Integer order = 1;
}
