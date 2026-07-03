package com.demo.dao;

import java.util.List;

import com.demo.entity.Employee;

public interface EmployeeDao {
	public Employee save(Employee employee);
	public Employee getById(int id);
	public List<Employee> getAllEmployees();
	public Employee update(Employee employee);
	public String delete(int id);
	List<Employee> getEmployeesByCity(String cityName);
	List<Employee> getByName(String name);
	List<Employee> getBySalaryGreaterThan(double salary);
	List<Employee> getByCity(String city);
}
