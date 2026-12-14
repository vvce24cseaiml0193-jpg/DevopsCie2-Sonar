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

    // Intentionally introduced code smell
    public boolean isPositive(int number) {
        if (number > 0) {
            return true;
        } else if (number < 0) {
            return false;
        } else if (number > 0) {
            return true;
        } else {
            return false;
        }
    }

    // Intentionally introduced duplicate code
    public boolean isPositiveAgain(int number) {
        if (number > 0) {
            return true;
        } else if (number < 0) {
            return false;
        } else if (number > 0) {
            return true;
        } else {
            return false;
        }
    }
}