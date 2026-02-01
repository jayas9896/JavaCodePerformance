package com.example;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.InvocationInterceptor;
import org.junit.jupiter.api.extension.ReflectiveInvocationContext;
import com.example.profiling.Profiled;
import com.example.bench.Benchmark;
import com.example.bench.BenchmarkResult;

import java.lang.reflect.Method;
import java.util.concurrent.Callable;

public class BenchmarkExtension implements InvocationInterceptor {

    @Override
    public void interceptTestMethod(Invocation<Void> invocation, ReflectiveInvocationContext<Method> invocationContext, ExtensionContext extensionContext) throws Throwable {
        Method m = invocationContext.getExecutable();
        boolean profiled = m.isAnnotationPresent(Profiled.class) || m.getDeclaringClass().isAnnotationPresent(Profiled.class);
        if (!profiled) {
            invocation.proceed();
            return;
        }

        BenchmarkResult<Void> r = Benchmark.measure("test:" + m.getName(), new java.util.concurrent.Callable<Void>() {
            @Override
            public Void call() throws Exception {
                try {
                    invocation.proceed();
                    return null;
                } catch (Throwable t) {
                    if (t instanceof Exception) throw (Exception) t;
                    throw new RuntimeException(t);
                }
            }
        });
        System.out.print(r);
    }
}
