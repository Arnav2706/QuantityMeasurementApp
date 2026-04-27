package com.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.quantitymeasurement.QuantityLength.LengthUnit;

public class QuantityLengthTest {

    @Test
    public void given0FeetAnd0Feet_whenCompared_shouldReturnTrue() {
        QuantityLength feet1 = new QuantityLength(0.0, LengthUnit.FEET);
        QuantityLength feet2 = new QuantityLength(0.0, LengthUnit.FEET);
        assertEquals(feet1, feet2);
    }

    @Test
    public void given0InchesAnd0Inches_whenCompared_shouldReturnTrue() {
        QuantityLength inch1 = new QuantityLength(0.0, LengthUnit.INCHES);
        QuantityLength inch2 = new QuantityLength(0.0, LengthUnit.INCHES);
        assertEquals(inch1, inch2);
    }

    @Test
    public void given1FootAnd12Inches_whenCompared_shouldReturnTrue() {
        QuantityLength foot = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCHES);
        assertEquals(foot, inches);
    }

    @Test
    public void given12InchesAnd1Foot_whenCompared_shouldReturnTrue() {
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCHES);
        QuantityLength foot = new QuantityLength(1.0, LengthUnit.FEET);
        assertEquals(inches, foot);
    }

    @Test
    public void given1FootAnd1Inch_whenCompared_shouldReturnFalse() {
        QuantityLength foot = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inch = new QuantityLength(1.0, LengthUnit.INCHES);
        assertNotEquals(foot, inch);
    }

    @Test
    public void givenNull_whenCompared_shouldReturnFalse() {
        QuantityLength foot = new QuantityLength(1.0, LengthUnit.FEET);
        assertNotEquals(foot, null);
    }

    @Test
    public void givenDifferentClassType_whenCompared_shouldReturnFalse() {
        QuantityLength foot = new QuantityLength(1.0, LengthUnit.FEET);
        assertNotEquals(foot, new Object());
    }

    @Test
    public void givenValidAndInvalidNumber_whenConstructed_shouldHandleGracefully() {
        assertThrows(IllegalArgumentException.class, () -> new QuantityLength(Double.NaN, LengthUnit.FEET));
    }

    @Test
    public void givenNullUnit_whenConstructed_shouldHandleGracefully() {
        assertThrows(IllegalArgumentException.class, () -> new QuantityLength(1.0, null));
    }

    @Test
    public void given3FeetAnd1Yard_whenCompared_shouldReturnTrue() {
        QuantityLength feet = new QuantityLength(3.0, LengthUnit.FEET);
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARDS);
        assertEquals(feet, yard);
    }

    @Test
    public void given1FootAnd1Yard_whenCompared_shouldReturnFalse() {
        QuantityLength foot = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARDS);
        assertNotEquals(foot, yard);
    }

    @Test
    public void given1InchAnd1Yard_whenCompared_shouldReturnFalse() {
        QuantityLength inch = new QuantityLength(1.0, LengthUnit.INCHES);
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARDS);
        assertNotEquals(inch, yard);
    }

    @Test
    public void given36InchesAnd1Yard_whenCompared_shouldReturnTrue() {
        QuantityLength inches = new QuantityLength(36.0, LengthUnit.INCHES);
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARDS);
        assertEquals(inches, yard);
    }

    @Test
    public void given1YardAnd3Feet_whenCompared_shouldReturnTrue() {
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARDS);
        QuantityLength feet = new QuantityLength(3.0, LengthUnit.FEET);
        assertEquals(yard, feet);
    }

    @Test
    public void given1YardAnd36Inches_whenCompared_shouldReturnTrue() {
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARDS);
        QuantityLength inches = new QuantityLength(36.0, LengthUnit.INCHES);
        assertEquals(yard, inches);
    }

    @Test
    public void given2InchesAnd5Centimeters_whenCompared_shouldReturnTrue() {
        QuantityLength inches = new QuantityLength(2.0, LengthUnit.INCHES);
        QuantityLength cm = new QuantityLength(5.08, LengthUnit.CENTIMETERS);
        assertEquals(inches, cm);
    }

    @Test
    public void given1Foot_whenConvertedToInches_shouldReturn12() {
        double result = QuantityLength.convert(1.0, LengthUnit.FEET, LengthUnit.INCHES);
        assertEquals(12.0, result, 0.001);
    }

    @Test
    public void given1Yard_whenConvertedToFeet_shouldReturn3() {
        double result = QuantityLength.convert(1.0, LengthUnit.YARDS, LengthUnit.FEET);
        assertEquals(3.0, result, 0.001);
    }

    @Test
    public void given2Inches_whenConvertedToCentimeters_shouldReturn5_08() {
        double result = QuantityLength.convert(2.0, LengthUnit.INCHES, LengthUnit.CENTIMETERS);
        assertEquals(5.08, result, 0.001);
    }

    @Test
    public void givenInvalidInputs_whenConverted_shouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> QuantityLength.convert(Double.NaN, LengthUnit.FEET, LengthUnit.INCHES));
        assertThrows(IllegalArgumentException.class, () -> QuantityLength.convert(1.0, null, LengthUnit.INCHES));
        assertThrows(IllegalArgumentException.class, () -> QuantityLength.convert(1.0, LengthUnit.FEET, null));
    }
}
