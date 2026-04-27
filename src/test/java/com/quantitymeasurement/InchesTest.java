package com.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InchesTest {

    @Test
    public void given0InchesAnd0Inches_whenCompared_shouldReturnTrue() {
        Inches inches1 = new Inches(0.0);
        Inches inches2 = new Inches(0.0);
        assertEquals(inches1, inches2);
    }

    @Test
    public void given0InchesAnd1Inch_whenCompared_shouldReturnFalse() {
        Inches inches1 = new Inches(0.0);
        Inches inches2 = new Inches(1.0);
        assertNotEquals(inches1, inches2);
    }

    @Test
    public void givenNullInches_whenCompared_shouldReturnFalse() {
        Inches inches1 = new Inches(0.0);
        assertNotEquals(inches1, null);
    }

    @Test
    public void givenReferenceToSameObject_whenCompared_shouldReturnTrue() {
        Inches inches1 = new Inches(0.0);
        assertEquals(inches1, inches1);
    }

    @Test
    public void givenDifferentClassType_whenCompared_shouldReturnFalse() {
        Inches inches1 = new Inches(0.0);
        assertNotEquals(inches1, new Object());
    }

    @Test
    public void givenValidAndInvalidNumber_whenConstructed_shouldHandleGracefully() {
        assertThrows(IllegalArgumentException.class, () -> new Inches(Double.NaN));
    }
}
