package com.itheima.aop;


import com.alibaba.fastjson.JSONObject;
import com.itheima.mapper.OperateLogMapper;
import com.itheima.pojo.OperateLog;
import com.itheima.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Component
@Aspect
public class LogAspect {
    // 从请求头中获取操作人ID
    @Autowired
    private HttpServletRequest request;

    @Autowired
    private OperateLogMapper operateLogMapper;

    @Around("@annotation(com.itheima.anno.MyLog)")
/*
    @Around("execution(com.alibaba.fastjson.*service *())")
*/
    public Object log(ProceedingJoinPoint joinPoint) throws Throwable {
        log.info("记录日志...");
        long begin = System.currentTimeMillis();//记录开始时间
        Object result = joinPoint.proceed();//执行目标方法
        long end = System.currentTimeMillis();//记录结束时间

        // 记录日志
        OperateLog operateLog = new OperateLog();
        // 获取参数操作人ID
        String JWT = request.getHeader("token");
        Claims claims = JwtUtils.parseJWT(JWT);

// 修改这里：根据你登录存入的 key 来获取，通常是 "id"
        Object idObj = claims.get("id");
        if (idObj != null) {
            operateLog.setOperateUser(Integer.parseInt(idObj.toString()));
        } else {
            log.warn("JWT中未找到用户ID");
            operateLog.setOperateUser(0); // 或者设个默认值
        }
        // 获取操作时间
        operateLog.setOperateTime(LocalDateTime.now());
        // 获取类名
        operateLog.setClassName(joinPoint.getSignature().getDeclaringTypeName());
        // 获取方法名
        operateLog.setMethodName(joinPoint.getSignature().getName());
        // 获取方法参数
        operateLog.setMethodParams(joinPoint.getArgs().toString());
        // 获取方法返回值
        String jsonString = JSONObject.toJSONString(result);
        operateLog.setReturnValue(jsonString);
        // 获取方法耗时
        operateLog.setCostTime(end - begin);
        operateLogMapper.insert(operateLog);
        log.info("记录日志完成：{}", operateLog);
        return result;

    }
}
