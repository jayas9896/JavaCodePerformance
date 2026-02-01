package com.example;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;

public final class BenchmarkLogger {
    private static final Path DIR = Path.of("build", "benchmarks");
    private static final Path FILE = DIR.resolve("results.jsonl");

    private BenchmarkLogger() {}

    public static synchronized void log(BenchmarkResult<?> r) {
        try {
            if (!Files.exists(DIR)) Files.createDirectories(DIR);
            try (FileWriter fw = new FileWriter(FILE.toFile(), true)) {
                fw.write(serialize(r));
                fw.write(System.lineSeparator());
            }
        } catch (IOException e) {
            System.err.println("Failed to write benchmark log: " + e.getMessage());
        }
    }

    private static String serialize(BenchmarkResult<?> r) {
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        sb.append("\"name\":\"").append(r.name).append("\"");
        sb.append(",\"timestamp\":\"").append(r.timestamp).append("\"");
        sb.append(",\"durationNs\":").append(r.durationNs);
        sb.append(",\"memoryBefore\":").append(r.memoryBeforeBytes);
        sb.append(",\"memoryAfter\":").append(r.memoryAfterBytes);
        sb.append(",\"cpuBefore\":").append(r.cpuBeforeNs);
        sb.append(",\"cpuAfter\":").append(r.cpuAfterNs);
        sb.append('}');
        return sb.toString();
    }
}
