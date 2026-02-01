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
        BenchmarkResult<Object> r = Benchmark.measure(name, new java.util.concurrent.Callable<Object>() {
            @Override
            public Object call() throws Exception {
                try {
                    return pjp.proceed();
                } catch (Throwable t) {
                    if (t instanceof Exception) throw (Exception) t;
                    throw new RuntimeException(t);
                }
            }
        });
        System.out.print(r);
        return r.result;
    }
}
