package com.atguigu.spzx.manager.service;

import com.atguigu.spzx.model.entity.product.Brand;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface BrandService {
    void save(Brand brand);

    void deleteByIds(List<Long> asList);

    Brand getById(Long id);

    void update(Brand brand);

    PageInfo<Brand> list(Integer pageNum , Integer pageSize);

    List<Brand> list();
}