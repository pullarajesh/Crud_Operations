package com.spring.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
	
    // Before service method execution
    @Before("execution(* com.spring.service.LightService.*(..))")
    public void beforeMethod(JoinPoint joinPoint) {
        System.out.println("LOGGING : Method started -> "
                + joinPoint.getSignature().getName());
   
    }

    // After service method execution
    @After("execution(* com.spring.service.LightService.*(..))")
    public void afterMethod(JoinPoint joinPoint) {
        System.out.println("LOGGING : Method ended -> "
                + joinPoint.getSignature().getName());
    }
	
}
