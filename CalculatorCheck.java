package com.github.stokito.unitTestExample.calculator;

public class CalculatorCheck {

public static void check(String name, int actual, int expected) {
    if (actual == expected) {
        System.out.println(name + ": PASSED");
    } else {
        System.out.println(name + ": FAILED. Expected "
                + expected + ", got " + actual);
    }
}

public static void main(String[] args) {
    Calculator calculator = new Calculator();

    check("Sum", calculator.sum(2, 2), 4);
    check("Minus", calculator.minus(2, 2), 0);
    check("Divide", calculator.divide(6, 3), 2);
    check("Multiply", calculator.multiply(2, 3), 6);
}
}