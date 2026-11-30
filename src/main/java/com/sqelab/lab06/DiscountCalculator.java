package com.sqelab.lab06;

public class DiscountCalculator {

    public int calculateDiscount(int orderAmount, boolean isMember) {
        if (orderAmount >= 5000) {
            return orderAmount * 10 / 100;
        }
        return 0;
    }
}