package com.atguigu.spzx.manager.mapper;

import com.atguigu.spzx.model.entity.product.Brand;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BrandMapper {
    void save(Brand brand);

    void deleteByIds(List<Long> ids);

    Brand selectById(Long id);

    void update(Brand brand);

    List<Brand> selectAll();
}