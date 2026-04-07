package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class Time {
    @Around("execution(* com.itheima.service.*.*(..))")
    public Object time(ProceedingJoinPoint joinPoint) throws Throwable {
        //singature执行签名，获取方法签名
        Signature signature = joinPoint.getSignature();
        //获取方法类名getDeclaringTypeName()和方法名getName()
        String typeName = signature.getDeclaringTypeName();
        String name = signature.getName();
        log.info("业务层开始执行：{}.{}",typeName,name);
        long b = System.currentTimeMillis();
        Object proceed = joinPoint.proceed();
        long e = System.currentTimeMillis();
        log.info("业务层执行完成：{}.{}耗时：{}",typeName,name,e-b);
        return proceed;

    }
}
