package com.atguigu.spzx.manager.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileService {
    String upload(MultipartFile file, String module);

    void deleteFile(String path);
}
