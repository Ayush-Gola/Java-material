package com.example.demo.repository;
 
import org.springframework.data.repository.Repository;
 
import com.example.demo.entity.Customer;
 
public interface CustomerRepository extends Repository<Customer, Long>
{
	//add Customer
	Customer save(Customer customer);
	
	//find all customers
	Iterable<Customer> findAll();
 
}