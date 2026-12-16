package com.github.stokito.unitTestExample.calculator;

public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        System.out.println("Сложение: " + calculator.sum(2, 2));
        System.out.println("Вычитание: " + calculator.minus(2, 2));
        System.out.println("Деление: " + calculator.divide(6, 3));
        System.out.println("Умножение: " + calculator.multiply(2, 3));
    }
}