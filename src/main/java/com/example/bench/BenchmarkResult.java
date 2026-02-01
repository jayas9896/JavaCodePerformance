package com.example.bench;

import java.time.Instant;

public final class BenchmarkResult<T> {
    public final String name;
    public final T result;
    public final long durationNs;
    public final long memoryBeforeBytes;
    public final long memoryAfterBytes;
    public final long cpuBeforeNs;
    public final long cpuAfterNs;
    public final Instant timestamp;

    public BenchmarkResult(String name, T result, long durationNs, long memoryBeforeBytes, long memoryAfterBytes, long cpuBeforeNs, long cpuAfterNs, Instant timestamp) {
        this.name = name;
        this.result = result;
        this.durationNs = durationNs;
        this.memoryBeforeBytes = memoryBeforeBytes;
        this.memoryAfterBytes = memoryAfterBytes;
        this.cpuBeforeNs = cpuBeforeNs;
        this.cpuAfterNs = cpuAfterNs;
        this.timestamp = timestamp;
    }

    public long memoryDelta() {
        return memoryAfterBytes - memoryBeforeBytes;
    }

    public long cpuDelta() {
        if (cpuBeforeNs < 0 || cpuAfterNs < 0) return -1;
        return cpuAfterNs - cpuBeforeNs;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Benchmark '").append(name).append("' @ ").append(timestamp).append('\n');
        sb.append(String.format("  duration: %.3f ms (%,d ns)\n", durationNs / 1_000_000.0, durationNs));
        sb.append(String.format("  memory: before=%,d B after=%,d B delta=%,d B\n", memoryBeforeBytes, memoryAfterBytes, memoryDelta()));
        if (cpuBeforeNs >= 0 && cpuAfterNs >= 0) {
            sb.append(String.format("  cpu: before=%,d ns after=%,d ns delta=%,d ns\n", cpuBeforeNs, cpuAfterNs, cpuDelta()));
        }
        if (result != null) sb.append("  result: ").append(result.toString()).append('\n');
        return sb.toString();
    }
}
