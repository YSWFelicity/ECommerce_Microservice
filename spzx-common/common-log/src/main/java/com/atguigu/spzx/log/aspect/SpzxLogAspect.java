package com.atguigu.spzx.log.aspect;

import com.alibaba.fastjson.JSON;
import com.atguigu.spzx.common.util.AuthUtil;
import com.atguigu.spzx.log.anno.SysOperLog;
import com.atguigu.spzx.log.service.SysOperLogService;
//import ;
import com.atguigu.spzx.common.util.IpUtil;
import com.atguigu.spzx.model.entity.sys.SysUser;
import com.atguigu.spzx.model.exception.SpzxException;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Date;

@Aspect
@Slf4j
public class SpzxLogAspect {
    @Resource
    SysOperLogService sysOperLogService;
    //环绕通知：目标方法的调用需要我们手动编写
    @Around(value = "@annotation(sysOperLog)") //使用方法的形参作为切入点
    public Object around(ProceedingJoinPoint joinPoint, SysOperLog sysOperLog){
        com.atguigu.spzx.model.entity.sys.SysOperLog operLog = new com.atguigu.spzx.model.entity.sys.SysOperLog();
        try {
            //1、模块标题： 通过SysOperLog注解对象携带
            operLog.setTitle(sysOperLog.title());
            //2、业务类型：crud  通过SysOperLog注解对象携带
            operLog.setBusinessType(String.valueOf(sysOperLog.bussinessType().getType()));
            //3、目标方法： 通过joinpoint获取
            MethodSignature signature = (MethodSignature) joinPoint.getSignature();
            String className = signature.getMethod().getDeclaringClass().getName();
            String methodName = signature.getMethod().getName();
            operLog.setMethod(className+"."+methodName);

            //4、请求方式： 可以通过request对象获取
            // 每次请求 springboot都会将request对象存到RequestContextHolder中共享
            ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            HttpServletRequest request = requestAttributes.getRequest();

            String requestMethod = request.getMethod();
            operLog.setRequestMethod(requestMethod);
            //5、操作类别：通过SysOperLog注解对象携带
            operLog.setOperatorType(sysOperLog.operType().name());
            //6、操作人： 通过登录拦截器获取(将ThreadLocal共享数据的对象提取到manager和当前模块都可以访问到的地方)
            SysUser sysUser = AuthUtil.get();
            operLog.setOperName(sysUser.getName());
            //7、访问的接口的路径：可以通过request对象获取
            String requestURL = request.getRequestURL().toString();
            operLog.setOperUrl(requestURL);
            //8、获取操作人的ip地址：request  通过课件中准备的工具类解析request获取ip地址
            String ipAddress = IpUtil.getIpAddress(request);
            operLog.setOperIp(ipAddress);
            //12、接口访问的时间：
            operLog.setOperTime(new Date());
//            log.info("环绕通知方法执行了");
            //1、获取目标方法的参数列表
            Object[] args = joinPoint.getArgs();
            //9、请求参数： 前端不一定提交了请求参数、也可能提交的是上传的文件  可以通过SysOperLog注解的属性判断是否需要保存
            if(sysOperLog.isSaveParams()){
                operLog.setOperParam(JSON.toJSONString(args));
            }

            //2、传入参数列表 执行目标方法  得到目标方法的结果
            Object result = joinPoint.proceed(args);
            //3、返回执行结果
            //10、响应结果：后端处理后不一定需要返回结果、也可能返回的是文件   可以通过SysOperLog注解的属性判断是否需要保存
            if(sysOperLog.isSaveResult()){
                operLog.setJsonResult(JSON.toJSONString(result));
            }
            //11、接口的执行状态是否异常：
            operLog.setStatus(0);
            return result;
        } catch (Throwable e) {
            operLog.setStatus(1);
            operLog.setErrorMsg(null);
            throw new SpzxException(ResultCodeEnum.ERROR,e);
        }finally {
            /*
                spring task 是springcontext包中提供的定时任务、自动缓存管理、异步工具
             */
            //保存操作日志
            sysOperLogService.save(operLog);

        }
    }


}
