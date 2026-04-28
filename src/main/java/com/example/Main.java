package com.example;

public class Main {

    private static final int FIVE = 5;
    private static final int THREE = 3;

    public static void main(String[] args) {
        System.out.println("Hello CI/CD Pipeline");

        int result = add(FIVE, THREE);
        System.out.println("Result: " + result);
    }

    public static int add(int a, int b) {
        return a + b;
    }
}