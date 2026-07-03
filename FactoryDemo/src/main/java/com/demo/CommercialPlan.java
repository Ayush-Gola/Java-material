package com.demo;

public class CommercialPlan implements Plan {
    private double rate;

    public void getRate() {
        rate = 7.50;
    }

    public void calculateBill(int units) {
        System.out.println("Commercial Bill: " + (units * rate));
    }
}

