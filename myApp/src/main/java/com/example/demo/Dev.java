package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Dev {
	@Autowired	//Field Conjection
	private Laptop laptop;
	
	public void build(){
		laptop.compile();
		System.out.println("Working on awesome project");
	}
}
