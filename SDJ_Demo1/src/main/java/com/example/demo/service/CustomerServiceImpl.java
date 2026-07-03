package com.example.demo.service;
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.example.demo.entity.Customer;
import com.example.demo.repository.CustomerRepository;
 
@Service
public class CustomerServiceImpl implements CustomerService
{
	@Autowired
	private CustomerRepository customerRepository;
 
	@Override
	public Customer addCustomer(Customer customer) {
		Customer saved= customerRepository.save(customer);
		return saved;
	}
 
	@Override
	public List<Customer> findAllCustomers() {
		
		//return customerRepository.findAll() is Iterable<Customer>,
		//so type cast it to List<Customer>
		List<Customer> customers = (List<Customer>) customerRepository.findAll();
		return customers;
	}
 
	@Override
	public Customer findCustomerById(Long id) {
		// TODO Auto-generated method stub
		//return customerRepository.findById(id).orElse(null);
		return null;
	}
 
	@Override
	public void deleteCustomerById(Long id) {
		// TODO Auto-generated method stub
		
	}
 
	@Override
	public Customer updateCustomerById(Long id, String name, String city, int age) {
		// TODO Auto-generated method stub
		return null;
	}
 
}