package com.session09ex05.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Aspect
@Component
public class SystemFailureMonitorAspect {

    @AfterThrowing(
            pointcut = "execution(* com.session09ex05.service.OrderService.*(..))",
            throwing = "ex"
    )
    public void logSystemFailure(JoinPoint joinPoint, Throwable ex) {
        try {
            String requestId = UUID.randomUUID().toString();
            MDC.put("requestId", requestId);

            log.error(
                    "System failure detected. requestId={}, class={}, method={}, errorMessage={}",
                    requestId,
                    joinPoint.getSignature().getDeclaringTypeName(),
                    joinPoint.getSignature().getName(),
                    ex.getMessage(),
                    ex
            );
        } finally {
            MDC.clear();
        }
    }
}