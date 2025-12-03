package com.example;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;
import org.junit.Test;

/**
 * Unit tests for Calculator class
 */
public class CalculatorTest {
    
    @Test
    public void testAddition() {
        assertEquals("Addition failed", 15, Calculator.add(10, 5));
        assertEquals("Adding negatives failed", -5, Calculator.add(-10, 5));
        assertEquals("Adding zeros failed", 0, Calculator.add(0, 0));
    }
    
    @Test
    public void testSubtraction() {
        assertEquals("Subtraction failed", 5, Calculator.subtract(10, 5));
        assertEquals("Subtracting negatives failed", 15, Calculator.subtract(10, -5));
        assertEquals("Subtracting from itself failed", 0, Calculator.subtract(10, 10));
    }
    
    @Test
    public void testMultiplication() {
        assertEquals("Multiplication failed", 50, Calculator.multiply(10, 5));
        assertEquals("Multiplying by zero failed", 0, Calculator.multiply(10, 0));
        assertEquals("Multiplying negatives failed", 50, Calculator.multiply(-10, -5));
    }
    
    @Test
    public void testDivision() {
        assertEquals("Division failed", 2, Calculator.divide(10, 5));
        assertEquals("Division with remainder failed", 2, Calculator.divide(11, 5));
    }
    
    @Test
    public void testDivisionByZero() {
        try {
            Calculator.divide(10, 0);
            fail("Expected ArithmeticException for division by zero");
        } catch (ArithmeticException e) {
            assertEquals("Wrong error message", "Cannot divide by zero", e.getMessage());
        }
    }
}
