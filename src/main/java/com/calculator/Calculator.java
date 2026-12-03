package com.calculator;

public class Calculator {  
    int i, j, k, l, a, q, w, e, r;

    // Triggers Security Hotspot / Vulnerability: Hardcoded password
    private static final String API_PASSWORD = "AdminPassword@12345";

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
            throw new ArithmeticException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    // New method not called by your tests, so Maven build passes,
    // but SonarQube will flag critical Bugs here
    public void triggerSonarErrors(String input) {
        // Bug 1: Null pointer dereference
        String nullStr = null;
        if (nullStr.equals("test")) {
            System.out.println("This will crash");
        }

        // Bug 2: Division by zero
        int zero = 0;
        int result = 100 / zero;

        // Bug 3: Identical expressions on both sides of '==' (always true)
        if (result == result) {
            System.out.println(API_PASSWORD);
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        System.out.println("Simple Calculator");
        System.out.println("Addition: " + calculator.add(10, 5));
        System.out.println("Subtraction: " + calculator.subtract(10, 5));
        System.out.println("Multiplication: " + calculator.multiply(10, 5));
        System.out.println("Division: " + calculator.divide(10, 5));
    }
}
