package com.atguigu.spzx.manager.mapper;

import com.atguigu.spzx.model.entity.product.Brand;
import com.atguigu.spzx.model.entity.product.CategoryBrand;
import com.atguigu.spzx.model.vo.product.CategoryBrandVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CategoryBrandMapper {
    List<CategoryBrandVO> selectByCondition(CategoryBrand categoryBrand);

    void save(CategoryBrand categoryBrand);

    void deleteByIds(List<Long> ids);

    CategoryBrand selectById(Long id);

    void update(CategoryBrand categoryBrand);

    List<Brand> selectBrandsByC3id(Long c3id);
}