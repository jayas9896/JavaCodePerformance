package com.example.bench;

import java.util.concurrent.TimeUnit;

public class BenchmarkDemo {
    public static void main(String[] args) {
        System.out.println("Running benchmark demo...");

        // small CPU-only task
        BenchmarkResult<Long> r1 = Benchmark.measure("sumRandomInts-1e6", () -> Examples.sumRandomInts(1_000_000));
        System.out.println(r1);

        // memory + CPU task
        BenchmarkResult<int[]> r2 = Benchmark.measure("sortRandom-2e6", () -> Examples.sortRandom(2_000_000));
        System.out.println(r2);

        // run a smaller one to reduce memory pressure
        BenchmarkResult<Void> r3 = Benchmark.measureVoid("small-sleep", () -> {
            try { TimeUnit.MILLISECONDS.sleep(200); } catch (InterruptedException ignored) {}
        });
        System.out.println(r3);
    }
}
