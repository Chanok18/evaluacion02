package com.tecsup.evaluacion.apect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.tecsup.service.*.*(..))")
    public void antes(JoinPoint jp) {
        System.out.println("▶ Ejecutando: " + jp.getSignature().getName());
    }

    @AfterReturning("execution(* com.tecsup.service.*.*(..))")
    public void despues(JoinPoint jp) {
        System.out.println("✔ Finalizó: " + jp.getSignature().getName());
    }
}
