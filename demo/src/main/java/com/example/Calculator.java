package com.example;

import org.apache.commons.math3.util.Precision;

/**
 * A simple calculator class with basic arithmetic operations.
 * It uses an external library for precision rounding.
 */
public class Calculator {

    /**
     * Adds two numbers.
     * @param a The first number.
     * @param b The second number.
     * @return The sum of a and b.
     */
    public double add(double a, double b) {
        return a + b;
    }

    /**
     * Subtracts the second number from the first.
     * @param a The first number.
     * @param b The second number.
     * @return The result of a - b.
     */
    public double subtract(double a, double b) {
        return a - b;
    }

    /**
     * Multiplies two numbers.
     * @param a The first number.
     * @param b The second number.
     * @return The product of a and b.
     */
    public double multiply(double a, double b) {
        return a * b;
    }

    /**
     * Divides the first number by the second.
     * Throws an IllegalArgumentException if the divisor is zero.
     * @param a The dividend.
     * @param b The divisor.
     * @return The result of a / b.
     */
    public double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisor cannot be zero.");
        }
        return a / b;
    }

    /**
     * Calculates the square root of a number, rounded to 2 decimal places.
     * Uses Apache Commons Math for precision rounding.
     * @param a The number to calculate the square root of.
     * @return The rounded square root.
     */
    public double sqrtAndRound(double a) {
        double result = Math.sqrt(a);
        return Precision.round(result, 2);
    }
}