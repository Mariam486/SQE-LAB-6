package com.sqelab.lab06;

public class DiscountCalculator {

    public int calculateDiscount(int orderAmount, boolean isMember) {
        int percent = 0;

        if (orderAmount >= 5000) {
            percent = 10;
        }

        if (isMember) {
            percent = percent + 5;
        }

        return orderAmount * percent / 100;
    }
}