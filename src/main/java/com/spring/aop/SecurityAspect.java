package com.spring.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;

@Aspect
@Component
public class SecurityAspect {

	@Autowired
    private HttpServletRequest request;

    // Apply security to controller methods
    @Before("execution(* com.spring.controller.LightController.*(..))")
    public void checkSecurity(JoinPoint joinPoint) {

        String role = request.getHeader("ROLE");

        if (role == null || !role.equals("ADMIN")) {
            throw new RuntimeException("ACCESS DENIED : Only ADMIN can access this API");
        }

        System.out.println("SECURITY : Access granted for role -> " + role);
    }
	
}

