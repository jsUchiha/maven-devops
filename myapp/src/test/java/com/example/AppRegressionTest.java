package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class AppRegressionTest {

    @Test
    void testAddition() {
        int a = 5;
        int b = 3;
        int sum = a + b;
        assertEquals(8, sum, "Addition result should be 8");
    }

    @Test
    void testStringConcat() {
        String s1 = "Hello";
        String s2 = "World";
        String result = s1 + " " + s2;
        assertEquals("Hello World", result, "Strings should concatenate with space");
    }
}
