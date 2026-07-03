package com.demo;
 
public class Address
{
	private String city;
	private String state;
	public Address(String city, String state) {
		super();
		this.city = city;
		this.state = state;
	}
	@Override
	public String toString() {
		return "\n-->Address [city=" + city + ", state=" + state + "]";
	}
	
	
 
}