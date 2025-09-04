package com.atguigu.spzx.manager.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface SysUserRoleMapper{


    void deleteByUserId(Long id);

    void assignRoles2User(@Param("userId")Long id,
                          @Param("roleIds") List<Long> roleIds);
}
