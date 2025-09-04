package com.atguigu.spzx.manager.service;


import com.atguigu.spzx.model.entity.product.Category;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface CategoryService {
    List<Category> listByPid(Long pid);

    void importCates(MultipartFile file);

    void exportCates(HttpServletResponse response);
}