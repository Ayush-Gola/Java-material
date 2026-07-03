package com.demo.service;
 
import java.util.List;
 
import com.demo.entity.Employee;
 
public interface EmployeeService
{
	public Employee saveEmployee(Employee employee);
	public Employee getEmployeeById(int id);
	public void deleteEmployee(int id);
	public List<Employee> getAllEmployees();
	public Employee updateEmployee(Employee employee);
	
 
}