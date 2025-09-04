package com.atguigu.spzx.manager.mapper;

import com.atguigu.spzx.model.entity.order.OrderStatistices;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface OrderStatisticsMapper {
    void save(OrderStatistices orderStatistics);

    List<OrderStatistices> selectByDate(@Param("begin") String begin, @Param("end") String end);
}