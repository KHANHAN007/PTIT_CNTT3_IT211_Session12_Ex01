package com.ex01.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.ex01.controller.*.*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        logger.info("Method được gọi: {}", joinPoint.getSignature().getName());
        logger.info("Tham số đầu vào: {}", Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(
            pointcut = "execution(* com.ex01.service.*.*(..))",
            returning = "result"
    )
    public void logAfterReturningService(
            JoinPoint joinPoint,
            Object result
    ) {

        logger.info("Method: {}", joinPoint.getSignature().getName());
        logger.info("Kết quả trả về: {}", result);
    }

    @Around("execution(* com.ex01.controller.*.*(..))")
    public Object measureExecutionTime(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long end = System.currentTimeMillis();
        logger.info("Method: {}", joinPoint.getSignature().getName());
        logger.info("Thời gian thực thi: {} ms", (end - start));
        return result;
    }
}