package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        Calculator calculator = new Calculator();
        System.out.println("Suma de 5 y 3: " + calculator.add(5, 3));
        System.out.println("Resta de 5 y 3: " + calculator.subtract(5, 3));
        System.out.println("Multiplicación de 5 y 3: " + calculator.multiply(5, 3));
        System.out.println("División de 5 y 3: " + calculator.divide(5, 3));
        System.out.println("Raíz cuadrada de 16, redondeada: " + calculator.sqrtAndRound(16));
    }
}