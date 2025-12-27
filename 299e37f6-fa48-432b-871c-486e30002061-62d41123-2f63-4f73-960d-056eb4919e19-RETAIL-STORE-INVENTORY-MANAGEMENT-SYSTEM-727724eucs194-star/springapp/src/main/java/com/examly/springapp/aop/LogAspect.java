package com.examly.springapp.aop;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LogAspect {

    // Logs before any method in controller package is executed
    @Before("execution(* com.examly.springapp.controller..*(..))")
    public void logBeforeControllerMethods() {
        System.out.println("A controller method was called");
    }
}
