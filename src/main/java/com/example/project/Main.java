package com.example.project;

/**
 * Main class for the Java Project
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("Hello, Java Project!");
        
        Calculator calculator = new Calculator();
        int result = calculator.add(5, 3);
        System.out.println("5 + 3 = " + result);
    }
}
