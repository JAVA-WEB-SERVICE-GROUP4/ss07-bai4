package com.k24.bai4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditLoggingAspect {

    @AfterThrowing(pointcut = "execution(* com.example.elearning.service..*(..))", throwing = "ex")
    public void logException(JoinPoint joinPoint, Exception ex) {
        String methodName = joinPoint.getSignature().toShortString();
        System.err.println("AUDIT LOG: Lỗi tại " + methodName + " - " + ex.getMessage());
        ex.printStackTrace(); // ghi chi tiết stacktrace vào log file
    }
}
