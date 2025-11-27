package com.itheima.aop;

import com.itheima.anno.LogOperation;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Aspect
public class MyAspect5 {

    // @Before("execution(public void com.itheima.service.impl.DeptServiceImpl.delete(java.lang.Integer))")
    // @Before("execution(void com.itheima.service.impl.DeptServiceImpl.delete(java.lang.Integer))")
    // @Before("execution(* com.itheima.service.impl.DeptServiceImpl.delete(java.lang.Integer))")
    // @Before("execution(* com.*.service.impl.DeptServiceImpl.delete(java.lang.Integer))")
    // @Before("execution(* com.itheima.service.impl.*.delete(java.lang.Integer))")
    // @Before("execution(* com.itheima.service.impl.*.*(java.lang.Integer))")
    // @Before("execution(* com.itheima.service.impl.*.del*(java.lang.Integer))")
    // @Before("execution(* com.itheima.service.impl.*.*(*))")
    // @Before("execution(* com.itheima.service.impl.*.*(..))")
    // @Before("execution(* com.itheima.service.impl.*Impl.*(..))")
    // @Before("execution(* com.itheima.service.*.*(..))")
    // @Before("execution(* com.itheima.service.impl.DeptServiceImpl.delete(..)) || execution(* com.itheima.service.impl.DeptServiceImpl.list(..)))")
    @Before("@annotation(com.itheima.anno.LogOperation)")
    public void before() {
        log.info("annotation before");
    }
}
