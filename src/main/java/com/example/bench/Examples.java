package com.example.bench;

import com.example.profiling.Profiled;

import java.util.Arrays;
import java.util.Random;

public final class Examples {
    private Examples() {}

    // Random CPU work: sum of random ints
    public static long sumRandomInts(int n) {
        Random r = new Random(123);
        long sum = 0L;
        for (int i = 0; i < n; i++) {
            sum += r.nextInt();
        }
        return sum;
    }

    // Allocate and sort an array of n ints
    public static int[] sortRandom(int n) {
        Random r = new Random(456);
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = r.nextInt();
        Arrays.sort(a);
        return a;
    }

    // A CPU-bound method to compute Fibonacci iteratively
    @Profiled
    public static long computeFibonacci(int n) {
        if (n <= 0) return 0;
        if (n == 1) return 1;
        long a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            long c = a + b;
            a = b;
            b = c;
        }
        return b;
    }
}
