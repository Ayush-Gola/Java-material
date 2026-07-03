package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MyAppApplication {

	public static void main(String[] args) {
		
		
//		SpringApplication.run(MyAppApplication.class, args);
		
//		Dev obj =new Dev();
//		obj.build();
		
		ApplicationContext context= SpringApplication.run(MyAppApplication.class, args);
		
		Dev obj=context.getBean(Dev.class);
		obj.build();
		
	}

}
