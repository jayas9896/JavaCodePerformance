# Java 21 Minimal App
# JavaCodePerformance

This project demonstrates lightweight profiling and benchmarking helpers for Java 21.

Overview
--------
- Annotation-based profiling with `@Profiled` (AspectJ / agent / JUnit extension).
- Programmatic benchmarking via `com.example.bench.Benchmark`.
- JSONL logging of benchmark results: `build/benchmarks/results.jsonl`.
- Aggregation task: `./gradlew aggregateBenchmarks` -> `build/reports/benchmarks/index.html`.

How to profile or benchmark a method
-----------------------------------

There are two main ways to profile a method:

1) Annotation-based automatic profiling

- Add the `@Profiled` annotation to any method you want measured.
- When tests run with the included `BenchmarkExtension` or when AspectJ/agent is active, the method will be measured and logged.

Example:

```java
import com.example.profiling.Profiled;

public class MyService {
	@Profiled
	public int compute(int n) { ... }
}
```

2) Programmatic benchmarking (recommended for controlled measurements)

- Use `com.example.bench.Benchmark.measure(...)` for single-shot timings.
- Use `com.example.bench.Benchmark.measureRepeated(...)` to run the method N times and get the average duration per call.

Single-shot measurement:

```java
import com.example.bench.Benchmark;
import com.example.bench.BenchmarkResult;

BenchmarkResult<Integer> r = Benchmark.measure("MyService.compute", () -> myService.compute(30));
System.out.println(r);
```

Averaged measurement (multiple iterations)

If you will call a method many times (for example 10,000) and want the average duration per call, use `measureRepeated`:

```java
// average over 10k calls, returns last call result (or null for void variant)
BenchmarkResult<Integer> avg = Benchmark.measureRepeated("MyService.compute", () -> myService.compute(30), 10_000);
System.out.println("Average ms: " + (avg.durationNs / 1_000_000.0));
```

Notes about `measureRepeated`:
- `durationNs` in the returned `BenchmarkResult` is the average duration per iteration (nanoseconds).
- Memory and CPU deltas are measured before the first iteration and after the last iteration.
- The `result` field contains the last invocation's return value.

Generating an HTML report
-------------------------

Run the Gradle task to aggregate JSONL logs into an HTML table:

```powershell
./gradlew aggregateBenchmarks
# report -> build/reports/benchmarks/index.html
```

Tips for reliable benchmarking
------------------------------
- Run warmup iterations before measuring to allow the JIT to optimize the code.
- Run multiple full experiments and compare averages.
- Avoid measuring code that allocates a lot of memory unless that's part of the goal.
- For rigorous microbenchmarks consider using JMH — this utility is a lightweight helper for quick checks.

Want more?
-----------
I can add:
- A `measureWarmup` variant that runs warmup iterations before measuring.
- Per-iteration statistics (min/max/median/stddev) and CSV/JSON export.
- A richer HTML report with charts.

Happy benchmarking — tell me which enhancements you want next.

Warmup examples
---------------

Single-shot with warmup:

```java
// run 5 warmup iterations, then measure one call
BenchmarkResult<Integer> r = Benchmark.measureWarmup("MyService.compute", () -> myService.compute(30), 5);
System.out.println("Measured ms: " + (r.durationNs / 1_000_000.0));
```

Repeated measurement with warmup:

```java
// run 5 warmup iterations, then measure average over 10_000 iterations
BenchmarkResult<Integer> avg = Benchmark.measureWarmupRepeated("MyService.compute", () -> myService.compute(30), 5, 10_000);
System.out.println("Average ms: " + (avg.durationNs / 1_000_000.0));
```

Void variants are available as `measureVoidWarmup` and `measureVoidWarmupRepeated`.
