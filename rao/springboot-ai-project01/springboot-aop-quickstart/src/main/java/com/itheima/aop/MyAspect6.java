package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Slf4j
@Component
public class MyAspect6 {

    @Before("execution(* com.itheima.service.impl.*.*(..))")
    public void before(JoinPoint joinPoint) {
        // 获取目标对象
        Object target = joinPoint.getTarget();
        log.info("目标对象:{}", target);

        // 获取目标类
        String className = joinPoint.getClass().getName();
        log.info("目标类:{}", className);

        // 获取目标方法
        String method = joinPoint.getSignature().getName();
        log.info("目标方法:{}", method);

        // 获取目标参数
        Object[] args = joinPoint.getArgs();
        log.info("目标参数:{}", args);
    }
}
