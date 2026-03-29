
package com.example.demo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import com.example.demo.annotation.AdminOnly;

@Aspect
@Component
public class PermissionAspect {
    @Before("@annotation(adminOnly)")
    public void checkPermission(JoinPoint joinPoint, AdminOnly adminOnly){
        String methodName = joinPoint.getSignature().getName();
        System.out.println("AOP 前置通知：进入方法" + methodName);
        System.out.println("AOP 权限校验通过");
    }
    
}
