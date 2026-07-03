package com.example.demo;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
 
@SpringBootApplication
public class SpringBootProfilesApplication {
 
	@Autowired
	MyMessage myMessage;
	
	public static void main(String[] args) {
		SpringApplication.run(SpringBootProfilesApplication.class, args);
	}
	
	@Bean
	CommandLineRunner commandLineRunner() {
		return args -> {
			myMessage.getMessage();
		};
	}
	
	
 
}