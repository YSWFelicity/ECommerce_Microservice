package com.atguigu.spzx.model.vo.sys;

import com.atguigu.spzx.model.entity.sys.SysMenu;
import lombok.Data;

import java.util.List;

@Data
public class SysMenuVO{
    private String name;
    private List<SysMenuVO> children;
}