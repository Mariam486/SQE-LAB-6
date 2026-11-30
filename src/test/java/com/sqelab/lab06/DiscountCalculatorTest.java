package com.sqelab.lab06;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class DiscountCalculatorTest {

    private final DiscountCalculator calculator = new DiscountCalculator();

    @Test
    void noDiscountBelow5000() {
        assertEquals(0, calculator.calculateDiscount(4999, false));
    }

    @Test
    void tenPercentFor5000OrMore() {
        assertEquals(500, calculator.calculateDiscount(5000, false));
    }
    @Test
    void memberGetsExtraFivePercent() {
    assertEquals(900, calculator.calculateDiscount(6000, true));
    }
    @Test
    void memberBelow5000GetsFivePercent() {
    assertEquals(50, calculator.calculateDiscount(1000, true));
    }
}