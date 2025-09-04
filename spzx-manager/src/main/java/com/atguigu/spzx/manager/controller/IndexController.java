package com.atguigu.spzx.manager.controller;

import com.atguigu.spzx.manager.service.SysUserService;
import com.atguigu.spzx.model.dto.sys.LoginDTO;
import com.atguigu.spzx.model.vo.common.R;
import com.atguigu.spzx.model.vo.sys.LoginVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@Slf4j
@CrossOrigin(allowCredentials = "true",originPatterns = "*")
@Tag(name="登录页模块")
@RequestMapping("/admin/system/index")
public class IndexController {

    @Resource
    SysUserService sysUserService;

    //http://192.168
    @Operation(summary = "登录接口") //一般通过该注解代替方法的注释
    @PostMapping("login")
    public R login(@RequestBody LoginDTO loginDTO){
        //POJO入参 和请求体获取的对象 都不可能为空
        LoginVO loginVO = sysUserService.login(loginDTO);
        //r.data.loginVO.token
        return R.ok().data("loginVO", loginVO);
    }
    /*
    * 获取图片验证码接口:
    *   需要返回验证码图片和它的内容缓存到redis的key
    *
    * */
    @GetMapping("generateCodeImg")
    public R generateCodeImg(){
        Map<String, Object> map = sysUserService.generateCodeImg();
        //r.data.loginVO.token
        return R.ok().data(map);
    }

    /*@GetMapping("userInfo")
    public R getUserInfo(@RequestHeader(value="token", required = false)String token){
        Map<String,Object> map = sysUserService.getUserInfo(token);
        return R.ok().data(map);
    }*/

    @GetMapping("userInfo")
    public R getUserInfo(){
        Map<String,Object> map = sysUserService.getUserInfo();
        return R.ok().data(map);
    }

    @Operation(summary = "注销接口")
    @PostMapping("logout")
    public R logout(@Parameter(description = "令牌", required = true, name = "token", in= ParameterIn.HEADER )
                        @RequestHeader(value="token", required = false)String token){
        sysUserService.logout(token);
        return R.ok();
    }
}
