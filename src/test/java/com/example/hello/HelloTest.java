package com.example.hello;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HelloTest {

    @Test
    void mainShouldPrintHelloWorld() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(outputStream, true, StandardCharsets.UTF_8));
            Hello.main(new String[]{});
        } finally {
            System.setOut(originalOut);
        }

        String printed = outputStream.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
        assertEquals("Hello, world!\n", printed);
    }
}
