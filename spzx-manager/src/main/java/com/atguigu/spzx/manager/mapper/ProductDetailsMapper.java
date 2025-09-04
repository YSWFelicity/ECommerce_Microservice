package com.atguigu.spzx.manager.mapper;

import com.atguigu.spzx.model.entity.product.ProductDetails;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProductDetailsMapper {
    void deleteById(Long id);

    void save(ProductDetails productDetails);

    ProductDetails selectById(Long id);

    void updateById(ProductDetails productDetails);
}
