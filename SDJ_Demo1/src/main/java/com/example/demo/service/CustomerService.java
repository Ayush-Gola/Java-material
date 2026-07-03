package com.example.demo.service;
 
import java.util.List;
 
import com.example.demo.entity.Customer;
 
public interface CustomerService
{
	// add Customer
	Customer addCustomer(Customer customer);
 
	// find all customers
	List<Customer> findAllCustomers();
 
	// find customer by id
	Customer findCustomerById(Long id);
 
	// delete customer by id
	void deleteCustomerById(Long id);
 
	// update customer by id
	Customer updateCustomerById(Long id, String name, String city, int age);
 
}