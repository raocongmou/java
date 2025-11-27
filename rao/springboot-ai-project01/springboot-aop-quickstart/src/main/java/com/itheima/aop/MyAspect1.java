package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Slf4j
@Component
public class MyAspect1 {

    @Pointcut("execution(* com.itheima.service.impl.*.*(..))")
    public void myPointcut() {}

    @Before("myPointcut()")
    public void before() {
        log.info("before...");
    }

    @Around("myPointcut()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {

        log.info("around...before");

        Object result = joinPoint.proceed();

        log.info("around...end");
        return result;
    }

    @After("myPointcut()")
    public void after() {
        log.info("after...");
    }

    @AfterReturning("myPointcut()")
    public void afterReturning() {
        log.info("afterReturning...");
    }

    @AfterThrowing("myPointcut()")
    public void afterThrowing() {
        log.info("afterThrowing...");
    }
}
