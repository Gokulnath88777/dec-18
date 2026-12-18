package com.example;

public class App {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("Hello from GitHub Actions demo!");
        System.out.println("2 + 3 = " + calc.add(2, 3));
        System.out.println("10 / 4 = " + calc.divide(10, 4));
        System.out.println("Is 17 prime? " + calc.isPrime(17));
    }
}
