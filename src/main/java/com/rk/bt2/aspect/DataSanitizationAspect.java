package com.rk.bt2.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class DataSanitizationAspect {

    @Around("execution(* com.rk.bt2.service.TicketService.bookTicket(..))")
    public Object sanitizePassengerName(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {

        Object[] args = joinPoint.getArgs();

        String passengerName = (String) args[1];

        passengerName = passengerName.trim().toUpperCase();

        args[1] = passengerName;

        return joinPoint.proceed(args);
    }
}