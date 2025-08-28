package com.intern.aopDemoLog.aop;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AopAspect {
    @Around("execution(* com.intern.aopDemoLog.Service.*.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
       long start=System.currentTimeMillis();
       Object results=joinPoint.proceed();
       long end= System.currentTimeMillis();
       System.out.println("Start time of prograam :"+ " " +start);
       System.out.println("End time of program :"+ " " + end);
       System.out.println(joinPoint.getSignature()+ " Execute in "+ (end-start)+" "+ "milliseconds");
       return results;
   }


}
