package com.sqelab.lab06;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class FeeDiscountCalculatorTest {

    @Test
    void feeBelow30000GetsNoDiscount() {
        FeeDiscountCalculator calculator = new FeeDiscountCalculator();
        assertEquals(0, calculator.calculateDiscount(29999, false));
    }

    @Test
    void fee30000GetsFivePercentDiscount() {
        FeeDiscountCalculator calculator = new FeeDiscountCalculator();
        assertEquals(1500, calculator.calculateDiscount(30000, false));
    }

    @Test
    void fee59999GetsFivePercentDiscount() {
        FeeDiscountCalculator calculator = new FeeDiscountCalculator();
        assertEquals(2999, calculator.calculateDiscount(59999, false));
    }

    @Test
    void fee60000GetsTenPercentDiscount() {
        FeeDiscountCalculator calculator = new FeeDiscountCalculator();
        assertEquals(6000, calculator.calculateDiscount(60000, false));
    }

    @Test
    void siblingGetsExtraFivePercent() {
        FeeDiscountCalculator calculator = new FeeDiscountCalculator();
        assertEquals(3000, calculator.calculateDiscount(30000, true));
    }

    @Test
    void negativeFeeThrowsException() {
        FeeDiscountCalculator calculator = new FeeDiscountCalculator();
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateDiscount(-1000, false));
    }
    @Test
    void siblingGetsExtraFivePercentOn60000Fee() {
    FeeDiscountCalculator calculator = new FeeDiscountCalculator();
    assertEquals(9000, calculator.calculateDiscount(60000, true));
    }
}