package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Slf4j
@Component
@Order(4)
public class MyAspect4 {

    @Before("execution(* com.itheima.service.impl.*.*(..))")
    public void before() {
        log.info("MyAspect4 before...");
    }

    @After("execution(* com.itheima.service.impl.*.*(..))")
    public void after() {
        log.info("MyAspect4 after...");
    }
}
