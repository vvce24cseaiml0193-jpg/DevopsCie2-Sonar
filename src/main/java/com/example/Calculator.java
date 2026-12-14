package com.example;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }

    public int badMethod() {
        String value = null;
        return value.length();
    }

    public void unusedMethod() {
        int unused = 100;
    }

    public boolean checkNumber(int number) {
        if (number > 0) {
            return true;
        } else if (number > 0) {
            return true;
        } else {
            return false;
        }
    }

    public int infiniteLoop() {
        while (true) {
            // Intentional infinite loop
        }
    }
}