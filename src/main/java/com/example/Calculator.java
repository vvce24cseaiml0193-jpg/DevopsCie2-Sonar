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

    public String checkMarks(int marks) {
        if (marks >= 35) {
            return "Pass";
        } else if (marks >= 35) {
            return "Average";
        } else {
            return "Fail";
        }
    }

    public String checkAge(int age) {
        if (age >= 18) {
            return "Adult";
        } else if (age >= 18) {
            return "Eligible";
        } else {
            return "Minor";
        }
    }
}