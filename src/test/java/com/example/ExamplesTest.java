package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

class ExamplesTest {

    @Test
    void computeFibonacci_profiledPrintsBenchmark() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        System.setOut(new PrintStream(baos));
        try {
            long res = Examples.computeFibonacci(30);
            // verify result correctness
            Assertions.assertEquals(832040L, res);

            String out = baos.toString();
            // Aspect prints benchmark result lines containing the method name
            Assertions.assertTrue(out.contains("Examples.computeFibonacci") || out.contains("computeFibonacci"), "Expected profiling output in stdout");
        } finally {
            System.setOut(originalOut);
        }
    }
}
