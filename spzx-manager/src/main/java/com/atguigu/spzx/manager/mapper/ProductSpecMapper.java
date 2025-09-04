package com.atguigu.spzx.manager.mapper;

import com.atguigu.spzx.model.entity.product.ProductSpec;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProductSpecMapper {
    void save(ProductSpec productSpec);

    void deleteByIds(List<Long> ids);

    ProductSpec selectById(Long id);

    void update(ProductSpec productSpec);

    List<ProductSpec> selectAll();
}
