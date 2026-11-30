package com.sqelab.lab06;

public class FeeDiscountCalculator {

    public int calculateDiscount(int fee, boolean hasSibling) {

        if (fee < 0) {
            throw new IllegalArgumentException("Fee cannot be negative");
        }

        int discountRate = 0;

        if (fee >= 60000) {
            discountRate = 10;
        } else if (fee >= 30000) {
            discountRate = 5;
        }

        if (hasSibling) {
            discountRate += 5;
        }

        return fee * discountRate / 100;
    }
}