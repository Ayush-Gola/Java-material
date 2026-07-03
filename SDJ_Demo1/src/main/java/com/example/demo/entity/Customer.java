package com.example.demo.entity;
 
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
 
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Customer 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String city;
	private int age;
	public Customer(String name, String city, int age) {
		super();
		this.name = name;
		this.city = city;
		this.age = age;
	}

}