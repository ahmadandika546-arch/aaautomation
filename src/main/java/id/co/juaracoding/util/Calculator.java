package id.co.juaracoding.util;

import java.util.logging.Logger;

public class Calculator {
    private static final Logger LOGGER = Logger.getLogger(Calculator.class.getName());

    // overloading
    void sum(int a, int b) {
        LOGGER.info(String.valueOf(a + b));
    }

    void sum(int a, int b, int c) {
        LOGGER.info(String.valueOf(a + b + c));
    }

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return (double) a / b;
    }
}