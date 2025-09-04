package com.atguigu.spzx.manager.service;

import com.atguigu.spzx.model.dto.product.ProductSaveDTO;
import com.atguigu.spzx.model.dto.product.ProductSearchDTO;
import com.atguigu.spzx.model.vo.product.ProductVO;
import com.github.pagehelper.PageInfo;

public interface ProductService {
    PageInfo<ProductVO> list(Integer pageNum, Integer pageSize, ProductSearchDTO productSearchDTO);

    void deleteById(Long id);

    void save(ProductSaveDTO productSaveDTO);

    ProductSaveDTO getById(Long id);

    void updateById(ProductSaveDTO productSaveDTO);

    void updateStatus(Long id, Integer status);

    void updateAuditStatus(Long id, Integer auditStatus);
}
