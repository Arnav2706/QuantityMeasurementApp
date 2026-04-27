package com.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FeetTest {

    @Test
    public void given0FeetAnd0Feet_whenCompared_shouldReturnTrue() {
        Feet feet1 = new Feet(0.0);
        Feet feet2 = new Feet(0.0);
        assertEquals(feet1, feet2);
    }

    @Test
    public void given0FeetAnd1Foot_whenCompared_shouldReturnFalse() {
        Feet feet1 = new Feet(0.0);
        Feet feet2 = new Feet(1.0);
        assertNotEquals(feet1, feet2);
    }

    @Test
    public void givenNullFeet_whenCompared_shouldReturnFalse() {
        Feet feet1 = new Feet(0.0);
        assertNotEquals(feet1, null);
    }

    @Test
    public void givenReferenceToSameObject_whenCompared_shouldReturnTrue() {
        Feet feet1 = new Feet(0.0);
        assertEquals(feet1, feet1);
    }

    @Test
    public void givenDifferentClassType_whenCompared_shouldReturnFalse() {
        Feet feet1 = new Feet(0.0);
        assertNotEquals(feet1, new Object());
    }

    @Test
    public void givenValidAndInvalidNumber_whenConstructed_shouldHandleGracefully() {
        // As per requirements: "The class validates the input values to ensure they are numeric."
        // We handle this by throwing IllegalArgumentException if it's NaN or infinite.
        assertThrows(IllegalArgumentException.class, () -> new Feet(Double.NaN));
    }
}
