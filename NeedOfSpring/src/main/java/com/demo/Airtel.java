package com.demo;

public class Airtel implements SimCard {

    @Override
    public void call() {
        System.out.println("Airtel: Making a call");
    }

    @Override
    public void data() {
        System.out.println("Airtel: Using high-speed data");
    }

    @Override
    public void sms() {
        System.out.println("Airtel: Sending SMS");
    }
}
