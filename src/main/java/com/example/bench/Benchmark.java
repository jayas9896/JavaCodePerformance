package com.example.bench;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.time.Instant;
import java.util.concurrent.Callable;

public final class Benchmark {
    private Benchmark() {}

    public static <T> BenchmarkResult<T> measure(String name, Callable<T> callable) {
        Runtime rt = Runtime.getRuntime();
        ThreadMXBean tmb = ManagementFactory.getThreadMXBean();
        boolean cpuSupported = tmb.isCurrentThreadCpuTimeSupported();

        long memBefore = rt.totalMemory() - rt.freeMemory();
        long cpuBefore = cpuSupported ? tmb.getCurrentThreadCpuTime() : -1L;
        long start = System.nanoTime();
        T result;
        try {
            result = callable.call();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        long duration = System.nanoTime() - start;
        long cpuAfter = cpuSupported ? tmb.getCurrentThreadCpuTime() : -1L;
        long memAfter = rt.totalMemory() - rt.freeMemory();

        BenchmarkResult<T> res = new BenchmarkResult<>(name, result, duration, memBefore, memAfter, cpuBefore, cpuAfter, Instant.now());
        // automatic logging
        try {
            BenchmarkLogger.log(res);
        } catch (Exception ignored) {}
        return res;
    }

    public static BenchmarkResult<Void> measureVoid(String name, Runnable runnable) {
        return measure(name, () -> {
            runnable.run();
            return null;
        });
    }
}
