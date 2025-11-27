package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class RecordTimeAspect {

    @Around("execution(* com.itheima.service.impl.*.list(..))")
    public Object recordTime(ProceedingJoinPoint joinPoint) throws Throwable {
        // 记录方法运行的开始时间
        long begin = System.currentTimeMillis();

        // 执行原始的方法
        Object result = joinPoint.proceed();

        // 记录方法运行的结束时间，记录耗时
        long end = System.currentTimeMillis();
        log.info("方法: {} 方法执行耗时: {}", joinPoint.getSignature() , (end - begin));

        return result;
    }
}
