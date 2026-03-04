package com.example;

public class App {
    public static void main(String[] args) {
        int number = 6;  // You can change this number
        long factorial = 1;

        for(int i = 1; i <= number; i++) {
            factorial *= i;
        }

        System.out.println("Factorial of " + number + " is: " + factorial);
    }
}
