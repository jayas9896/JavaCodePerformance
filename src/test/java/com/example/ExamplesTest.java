package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import com.example.bench.Benchmark;
import com.example.bench.BenchmarkResult;
import com.example.bench.Examples;

class ExamplesTest {

    @Test
    void computeFibonacci_profiledPrintsBenchmark() {
        // Use Benchmark.measure directly to verify the utility works for the method
        BenchmarkResult<Long> r = Benchmark.measure("Examples.computeFibonacci", () -> Examples.computeFibonacci(30));
        // verify result correctness
        Assertions.assertEquals(832040L, r.result);
        // duration should be non-negative
        Assertions.assertTrue(r.durationNs >= 0, "Expected non-negative duration");
        // memory values present
        Assertions.assertTrue(r.memoryAfterBytes >= 0 && r.memoryBeforeBytes >= 0, "Expected memory measurements");
    }
}
