package com.atguigu.spzx.log.service.impl;

import com.atguigu.spzx.log.mapper.SysOperLogMapper;
import com.atguigu.spzx.log.service.SysOperLogService;
import com.atguigu.spzx.model.entity.sys.SysOperLog;
import jakarta.annotation.Resource;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class SysOperLogServiceImpl implements SysOperLogService {
    @Resource
    SysOperLogMapper sysOperLogMapper;
    @Async//标注的方法会异步执行
    @Override
    public void save(SysOperLog sysOperLog) {
//        try {
//            Thread.sleep(3000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
        sysOperLogMapper.save(sysOperLog);
    }
}
