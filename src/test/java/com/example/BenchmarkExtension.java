package com.example;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.InvocationInterceptor;
import org.junit.jupiter.api.extension.ReflectiveInvocationContext;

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

        BenchmarkResult<Void> r = Benchmark.measure("test:" + m.getName(), (Callable<Void>) () -> { invocation.proceed(); return null; });
        System.out.print(r);
    }
}
