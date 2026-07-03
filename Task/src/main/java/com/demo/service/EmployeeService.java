package com.demo.service;

import java.util.List;

import com.demo.entity.Employee;

public interface EmployeeService {

	Employee addEmployee(Employee employee);

	Employee getEmployeeById(int id);

	void updateEmployee(Employee employee);

	void deleteEmployee(int id);

	List<Employee> getAllEmployees();

}
