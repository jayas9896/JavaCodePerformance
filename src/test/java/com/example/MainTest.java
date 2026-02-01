package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import com.example.profiling.Profiled;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

@ExtendWith(com.example.BenchmarkExtension.class)
class MainTest {

    @Test
    @Profiled
    void mainPrintsHello() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        System.setOut(new PrintStream(baos));
        try {
            Main.main(new String[]{});
            String out = baos.toString();
            Assertions.assertTrue(out.contains("Hello Java 21!"), "Expected greeting in output");
        } finally {
            System.setOut(originalOut);
        }
    }
}
