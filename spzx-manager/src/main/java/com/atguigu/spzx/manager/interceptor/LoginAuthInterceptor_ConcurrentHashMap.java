package com.atguigu.spzx.manager.interceptor;

import com.alibaba.fastjson.JSON;
import com.atguigu.spzx.model.entity.sys.SysUser;
import com.atguigu.spzx.model.exception.SpzxException;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.concurrent.ConcurrentHashMap;

//@Component
public class LoginAuthInterceptor_ConcurrentHashMap implements HandlerInterceptor {

    //private static ConcurrentHashMap<Thread, SysUser> SYSUSER_MAP = new ConcurrentHashMap<>();
    private static ThreadLocal<SysUser> SYSUSER_THREAD_LOCAL = new ThreadLocal<>();
    @Resource
    StringRedisTemplate stringRedisTemplate;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //System.out.println(request.getRequestURI()+" , "+request.getMethod());

        if ("OPTIONS".equals(request.getMethod().toUpperCase())){
            return true;
        }
        String token = request.getHeader("token");
        String userInfoJson = null;
        if(StringUtils.isEmpty(token)){
            userInfoJson = stringRedisTemplate.opsForValue().get("sys:user:login:" + token);
        }

        if(StringUtils.isEmpty(userInfoJson)){
            throw new SpzxException(ResultCodeEnum.LOGIN_STATUS_ERROR);
        }

        SysUser sysUser = JSON.parseObject(userInfoJson, SysUser.class);
        SYSUSER_THREAD_LOCAL.set(sysUser);


        return true;
    }

    public static SysUser getSysUser(){
        return SYSUSER_THREAD_LOCAL.get();
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        System.out.println("afterCompletion--完成收尾操作");
        SYSUSER_THREAD_LOCAL.remove();
    }
}
