package org.example.java_web_service_session09_bai5.aspect;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.*;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Aspect
@Component
@Slf4j
public class SystemFailureMonitorAspect {

    @AfterThrowing(pointcut = "execution(* org.example.java_web_service_session09_bai5.service.OrderService.*(..))",
            throwing = "ex"
    )
    public void monitorSystemFailure(Exception ex) {
        try {
            String requestId = UUID.randomUUID().toString();

            MDC.put("requestId", requestId);

            log.error("System failure detected: {}", ex.getMessage(), ex);

        } finally {
            MDC.clear();
        }
    }
}
