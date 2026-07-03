package com.example.demo;
 
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
 
@Component
@ConfigurationProperties(prefix = "user")
public class User 
{
	private String fullname;
	//private String name;
	private String city;
	public String getFullname() {
		return fullname;
	}
 
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city)
	{
		this.city=city;
	}
}