package com.example;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;

@Aspect
public class ProfilingAspect {

    @Around("execution(@com.example.Profiled * *(..)) || execution(* *(..)) && @annotation(com.example.Profiled)")
    public Object aroundProfiled(ProceedingJoinPoint pjp) throws Throwable {
        MethodSignature sig = (MethodSignature) pjp.getSignature();
        String name = sig.getDeclaringType().getSimpleName() + "." + sig.getName();
        BenchmarkResult<Object> r = Benchmark.measure(name, () -> pjp.proceed());
        System.out.print(r);
        return r.result;
    }
}
