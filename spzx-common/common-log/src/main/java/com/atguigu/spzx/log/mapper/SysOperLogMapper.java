package com.atguigu.spzx.log.mapper;

import com.atguigu.spzx.model.entity.sys.SysOperLog;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SysOperLogMapper {
    void save(SysOperLog sysOperLog);
}
