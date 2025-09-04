package com.atguigu.spzx.model.vo.api.product;

import com.atguigu.spzx.model.entity.product.Product;
import com.atguigu.spzx.model.entity.product.ProductSku;
import com.atguigu.spzx.model.entity.product.ProductSpec;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class ProductItemVO {
    private ProductSku productSku;
    private Product product;
    private List<String> sliderUrlList;
    private List<String> detailsImageUrlList;
    private List<ProductSpecVO> specValueList;
    private Map<String, Long> skuSpecValueMap;
}
