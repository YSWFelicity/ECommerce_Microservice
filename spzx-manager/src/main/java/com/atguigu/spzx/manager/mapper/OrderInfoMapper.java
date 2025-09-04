package com.atguigu.spzx.manager.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.Map;

@Mapper
public interface OrderInfoMapper {

    Map<String, Object> selectOrderStatistics(String date);
}
