package com.atguigu.spzx.manager.controller;

import com.atguigu.spzx.model.vo.common.R;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class ApiController {
    @GetMapping
    public R test(){
        return R.ok();
    }
}
