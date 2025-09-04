package com.atguigu.spzx.manager.service.impl;

import com.atguigu.spzx.manager.mapper.CategoryBrandMapper;
import com.atguigu.spzx.manager.service.CategoryBrandService;
import com.atguigu.spzx.model.entity.product.Brand;
import com.atguigu.spzx.model.entity.product.CategoryBrand;
import com.atguigu.spzx.model.vo.product.CategoryBrandVO;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryBrandServiceImpl implements CategoryBrandService {
    @Resource
    CategoryBrandMapper categoryBrandMapper;
    @Override
    public PageInfo<CategoryBrandVO> list(Integer pageNum, Integer pageSize,
                                          CategoryBrand categoryBrand) {
        PageHelper.startPage(pageNum,pageSize);
        List<CategoryBrandVO> list = categoryBrandMapper.selectByCondition(categoryBrand);
        return new PageInfo<>(list);
    }

    @Override
    public void save(CategoryBrand categoryBrand) {
        categoryBrandMapper.save(categoryBrand);
    }

    @Override
    public void deleteByIds(List<Long> ids) {
        categoryBrandMapper.deleteByIds(ids);
    }

    @Override
    public CategoryBrand getById(Long id) {
        return categoryBrandMapper.selectById(id);
    }

    @Override
    public void update(CategoryBrand categoryBrand) {
        categoryBrandMapper.update(categoryBrand);
    }

    @Override
    public List<Brand> listBrandByC3id(Long c3id) {
        return categoryBrandMapper.selectBrandsByC3id(c3id);
    }
}