package com.atguigu.spzx.manager.mapper;

import com.atguigu.spzx.model.entity.sys.SysRole;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SysRoleMapper {
    List<SysRole> selectByKeyword(@Param("keyword") String keyword);

    void save(SysRole sysRole);

    void deleteByIds(List<Long> ids);

    SysRole selectById(Long id);

    void updateById(SysRole sysRole);

    List<SysRole> selectAllRolesAndIsChecked(Long userId);
}
