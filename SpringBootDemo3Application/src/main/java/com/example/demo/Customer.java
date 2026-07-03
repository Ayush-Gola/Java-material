package com.example.demo;
 
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
 
@Component
public class Customer
{
	@Value("${myname}")
	private String name;
 
	@Value("${mymessage}")
	private String message;
 
	public void display() {
		System.out.println("from @Value, Name: " + name + ", Message: " + message);
	}
}