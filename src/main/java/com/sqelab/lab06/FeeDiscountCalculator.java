package com.sqelab.lab06;

public class FeeDiscountCalculator {

    public int calculateDiscount(int fee, boolean hasSibling) {

        if (fee < 0) {
            throw new IllegalArgumentException("Fee cannot be negative");
        }

        int discount = 0;

        if (fee >= 30000 && fee < 60000) {
            discount = fee * 5 / 100;
        } else if (fee >= 60000) {
            discount = fee * 10 / 100;
        }

        if (hasSibling) {
            discount += fee * 5 / 100;
        }

        return discount;
    }
}