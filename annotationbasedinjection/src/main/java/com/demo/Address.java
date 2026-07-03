package com.demo;

import org.springframework.stereotype.Component;

@Component
public class Address {
    private String city;
    private String state;

    public Address() {
        System.out.println("Address bean created");
    }

    // Getters and Setters
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    @Override
    public String toString() {
        return city + ", " + state;
    }
}
