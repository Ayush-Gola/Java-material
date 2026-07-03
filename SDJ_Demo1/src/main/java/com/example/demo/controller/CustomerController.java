package com.example.demo.controller;
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
 
import com.example.demo.entity.Customer;
import com.example.demo.service.CustomerService;
 
@RestController
public class CustomerController
{
	@Autowired
	private CustomerService customerService;
	
	@GetMapping("/customers")
	public List<Customer> getAllCustomers()
	{
		return customerService.findAllCustomers();
	}
	
	@PostMapping("/customers")
	public Customer addCustomer(@RequestBody Customer customer)
	{
		return customerService.addCustomer(customer);
	}
	
	@GetMapping("/customers/{id}")
	public Customer getCustomerById(@PathVariable Long id)
	{
		return customerService.findCustomerById(id);
	}
 
}