package com.example.agent;

import com.example.bench.BenchmarkLogger;
import com.example.bench.BenchmarkResult;
import net.bytebuddy.asm.Advice;

import java.time.Instant;

public class AgentAdvice {

    @Advice.OnMethodEnter
    public static long[] enter() {
        long start = System.nanoTime();
        long memBefore = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        return new long[]{start, memBefore};
    }

    @Advice.OnMethodExit(onThrowable = Throwable.class)
    public static void exit(@Advice.Origin String method, @Advice.Enter long[] enter, @Advice.Return Object ret, @Advice.Thrown Throwable thrown) {
        long[] arr = enter == null ? new long[]{0L,0L} : enter;
        long start = arr[0];
        long memBefore = arr[1];
        long duration = System.nanoTime() - start;
        long memAfter = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        BenchmarkResult<Object> r = new BenchmarkResult<>(method, ret, duration, memBefore, memAfter, -1, -1, Instant.now());
        BenchmarkLogger.log(r);
    }
}
