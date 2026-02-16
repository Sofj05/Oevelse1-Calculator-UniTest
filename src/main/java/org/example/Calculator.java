package org.example;

public class Calculator {

    // Bruges i øvelse 1 i opgave 1
    public int add(int a, int b) {
        return a + b;
    }
    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    // Bruges i øvelse 1 i opgave 2
    public int divide(int a, int b) {
        if (b == 0) throw new IllegalArgumentException("Division by zero is not allowed");
        return a / b; }

    // Teste opgave 1
    public int square(int a) {return a * a; }

    // Teste opgave 2
    public int power(int base, int exponent) { return (int) Math.pow(base, exponent); }

    // Teste opgave 3
    public int sqrt(int a) {
        if (a < 0 ) throw new IllegalArgumentException("Negative numbers is not allowed");
        return (int) Math.sqrt(a); }


    public int[] firstNPositiveNumbers(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must not be negative");
        }
        int[] result = new int[n];

        for(int i = 0; i < n; i++) {
            result[i] = i + 1;
        }
        return  result;
    }
}
