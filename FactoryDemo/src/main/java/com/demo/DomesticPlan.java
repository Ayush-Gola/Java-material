package com.demo;

public class DomesticPlan implements Plan {
    private double rate;

    public void getRate() {
        rate = 3.50;
    }

    public void calculateBill(int units) {
        System.out.println("Domestic Bill: " + (units * rate));
    }
}

