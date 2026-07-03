package com.example.demo;
 
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
 
@Component
public class MyMessage
{
	@Value("${app.message}")
	String message;
 
	public void getMessage()
	{
		System.out.println( "Message from properties file: " + message);
	}
 
}
 