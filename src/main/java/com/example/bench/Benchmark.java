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

    /**
     * Measures a callable multiple times and returns a BenchmarkResult whose durationNs is the average
     * duration per iteration (in nanoseconds). The returned result contains the last invocation's
     * return value.
     */
    public static <T> BenchmarkResult<T> measureRepeated(String name, Callable<T> callable, int iterations) {
        if (iterations <= 0) throw new IllegalArgumentException("iterations must be > 0");
        Runtime rt = Runtime.getRuntime();
        ThreadMXBean tmb = ManagementFactory.getThreadMXBean();
        boolean cpuSupported = tmb.isCurrentThreadCpuTimeSupported();

        long memBefore = rt.totalMemory() - rt.freeMemory();
        long cpuBefore = cpuSupported ? tmb.getCurrentThreadCpuTime() : -1L;

        long totalDuration = 0L;
        T lastResult = null;
        for (int i = 0; i < iterations; i++) {
            long start = System.nanoTime();
            try {
                lastResult = callable.call();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            long dur = System.nanoTime() - start;
            totalDuration += dur;
        }

        long avgDuration = totalDuration / iterations;
        long cpuAfter = cpuSupported ? tmb.getCurrentThreadCpuTime() : -1L;
        long memAfter = rt.totalMemory() - rt.freeMemory();

        BenchmarkResult<T> res = new BenchmarkResult<>(name + " (avg over " + iterations + ")", lastResult, avgDuration, memBefore, memAfter, cpuBefore, cpuAfter, Instant.now());
        try {
            BenchmarkLogger.log(res);
        } catch (Exception ignored) {}
        return res;
    }

    public static BenchmarkResult<Void> measureVoidRepeated(String name, Runnable runnable, int iterations) {
        return measureRepeated(name, () -> {
            runnable.run();
            return null;
        }, iterations);
    }
}
