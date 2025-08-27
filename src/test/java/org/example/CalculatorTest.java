package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    @Test
    public void testAdd(){
        Calculator calculator = new Calculator();
        int result = calculator.add(3,4);
        assertEquals(7, result, "The result of 3+4 should be 7");
    }
    @Test
    public void testSubtract(){
        Calculator calculator = new Calculator();
        int result = calculator.subtract(-3,4);
        assertEquals(-7, result, "The result of -3-4 should be -7");
    }

}
