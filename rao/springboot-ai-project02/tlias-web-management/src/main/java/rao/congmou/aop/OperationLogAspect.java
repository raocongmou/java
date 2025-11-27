package rao.congmou.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import rao.congmou.mapper.OperateLogMapper;
import rao.congmou.pojo.OperateLog;
import rao.congmou.utils.CurrentHolder;

import java.time.LocalDateTime;
import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class OperationLogAspect {

    @Autowired
    private OperateLogMapper operateLogMapper;

    @Around("@annotation(rao.congmou.anno.Log)")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {

        // 操作时间
        LocalDateTime operateTime = LocalDateTime.now();

        // 开始时间
        Long start = System.currentTimeMillis();

        // 方法执行 获取返回值
        Object result = joinPoint.proceed();

        // 获取类名
        String className = joinPoint.getClass().getName();

        // 获取方法名
        String methodName = joinPoint.getSignature().getName();

        // 获取参数
        Object[] methodParams = joinPoint.getArgs();

        // 结束时间
        Long end = System.currentTimeMillis();

        // 操作耗时
        Long costTime = end - start;

        OperateLog operateLog = new OperateLog();
        // 插入操作人ID 从线程局部变量中获取
        // operateLog.setOperateEmpId(1);
        operateLog.setOperateEmpId(CurrentHolder.getCurrent());
        // 插入操作时间
        operateLog.setOperateTime(operateTime);
        // 插入操作类名
        operateLog.setClassName(className);
        // 插入操作方法名
        operateLog.setMethodName(methodName);
        // 插入操作方法参数
        operateLog.setMethodParams(Arrays.toString(methodParams));
        // 插入操作方法返回值
        operateLog.setReturnValue(result == null ? "void" : result.toString());
        // 插入操作耗时
        operateLog.setCostTime(costTime);

        log.info("日志对象:{}", operateLog);

        operateLogMapper.insert(operateLog);

        return result;
    }

}
