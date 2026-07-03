package com.demo;

public class Jio implements SimCard {

    @Override
    public void call() {
        System.out.println("Jio: Making a call");
    }

    @Override
    public void data() {
        System.out.println("Jio: Using 4G data");
    }

    @Override
    public void sms() {
        System.out.println("Jio: Sending SMS");
    }
}
