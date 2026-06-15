package com.library.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LogAspect {
    // 定义切点：service包下所有public方法
    @Pointcut("execution(public * com.library.service..*.*(..))")
    public void serviceMethod() {}

    // 环绕通知
    @Around("serviceMethod()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        // 获取方法名
        String methodName = joinPoint.getSignature().toShortString();
        // 获取参数
        Object[] args = joinPoint.getArgs();

        // 记录开始时间
        long startTime = System.currentTimeMillis();

        log.info("【开始执行】{} | 参数: {}", methodName, Arrays.toString(args));

        try {
            // 执行目标方法
            Object result = joinPoint.proceed();

            // 计算耗时
            long costTime = System.currentTimeMillis() - startTime;

            log.info("【执行成功】{} | 耗时: {}ms | 返回: {}", methodName, costTime, result);

            return result;

        } catch (Exception e) {
            // 计算耗时
            long costTime = System.currentTimeMillis() - startTime;

            log.error("【执行失败】{} | 耗时: {}ms | 异常: {}", methodName, costTime, e.getMessage(), e);

            throw e;
        }
    }
}
