package com.rk.bt2.aspect;

import com.rk.bt2.entity.ErrorLog;
import com.rk.bt2.repository.ErrorLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class FailureLoggingAspect {

    private final ErrorLogRepository errorLogRepository;

    @AfterThrowing(
            pointcut = "execution(* com.rk.bt2.service..*(..))",
            throwing = "ex"
    )
    public void logServiceFailure(
            JoinPoint joinPoint,
            Exception ex
    ) {

        ErrorLog errorLog = ErrorLog.builder()
                .timestamp(LocalDateTime.now())
                .methodName(joinPoint.getSignature().getName())
                .exceptionMessage(ex.getMessage())
                .build();

        errorLogRepository.save(errorLog);
    }
}