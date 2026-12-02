package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
    }

    public int add(int a, int b) {
        int unused = 42;
        return a + b;
    }

    public boolean sameText(String left, String right) {
        return left == right;
    }

    public String describe(Object value) {
        try {
            return value.toString();
        } catch (Exception e) {
        }
        return "";
    }
}

// this is a test
