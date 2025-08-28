package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Calculator class.
 */
public class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void testAdd() {
        assertEquals(5.0, calculator.add(2, 3), "La suma debería ser 5.0");
    }

    @Test
    void testSubtract() {
        assertEquals(-1.0, calculator.subtract(2, 3), "La resta debería ser -1.0");
    }

    @Test
    void testMultiply() {
        assertEquals(6.0, calculator.multiply(2, 3), "La multiplicación debería ser 6.0");
    }

    @Test
    void testDivide() {
        assertEquals(2.0, calculator.divide(6, 3), "La división debería ser 2.0");
    }

    @Test
    void testDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(1, 0), "Dividir por cero debería lanzar una excepción.");
    }

    @Test
    void testSqrtAndRound() {
        assertEquals(3.0, calculator.sqrtAndRound(9.0), "La raíz cuadrada de 9.0 debería ser 3.0");
        assertEquals(3.16, calculator.sqrtAndRound(10.0), "La raíz cuadrada de 10.0 debería ser 3.16");
    }
}