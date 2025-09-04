package com.atguigu.spzx.manager.service.impl;

import com.atguigu.spzx.manager.mapper.ProductSpecMapper;
import com.atguigu.spzx.manager.service.ProductSpecService;
import com.atguigu.spzx.model.entity.product.ProductSpec;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductSpecServiceImpl implements ProductSpecService {

    @Resource
    ProductSpecMapper productSpecMapper;
    @Override
    public void save(ProductSpec productSpec) {
        productSpecMapper.save(productSpec);
    }

    @Override
    public void deleteByIds(List<Long> ids) {
        productSpecMapper.deleteByIds(ids);
    }

    @Override
    public ProductSpec getById(Long id) {
        return productSpecMapper.selectById(id);
    }

    @Override
    public void update(ProductSpec productSpec) {
        productSpecMapper.update(productSpec);
    }

    @Override
    public PageInfo<ProductSpec> list(Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum,pageSize);
        List<ProductSpec> list = productSpecMapper.selectAll();
        return new PageInfo<>(list);
    }

    @Override
    public List<ProductSpec> list() {
        return productSpecMapper.selectAll();
    }
}
