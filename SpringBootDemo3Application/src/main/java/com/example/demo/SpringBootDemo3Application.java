package com.example.demo;
 
import java.util.Collections;
import java.util.Map;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.server.WebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.boot.web.servlet.server.ConfigurableServletWebServerFactory;
import org.springframework.context.annotation.Bean;
 
@SpringBootApplication
public class SpringBootDemo3Application implements WebServerFactoryCustomizer<ConfigurableServletWebServerFactory>
{
 
	@Autowired
	private Customer customer;
 
	@Autowired
	private User user;
 
	public static void main(String[] args) {
		SpringApplication springApplication = new SpringApplication(SpringBootDemo3Application.class);
		springApplication.setDefaultProperties(Map.of("server.port", "8081"));
		// Set the default port to 8081
		// If you want to set the default port to 8080, you can comment out the above line
 
 
		SpringApplication.run(SpringBootDemo3Application.class, args);
 
 
	}
  
	@Bean
	CommandLineRunner commandLineRunner() {
		return args -> {
			customer.display();
			System.out.println("from @ConfigurationProperties, Name: " + user.getFullname() + ", City: " + user.getCity());
		};
	}
 
	@Override
	public void customize(ConfigurableServletWebServerFactory factory) {
		// Customize the web server factory if needed
		factory.setPort(8086); // Set the port to 8086 which overrides the default port and port defined in application.properties
		factory.setDisplayName("My Custom Web Server");
		// You can add more customization here if required
	}
}