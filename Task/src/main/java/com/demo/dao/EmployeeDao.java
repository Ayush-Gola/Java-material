package com.demo.dao;

import java.util.List;

import com.demo.entity.Employee;

public interface EmployeeDao {

	Employee getById(int id);

	Employee add(Employee employee);

	void update(Employee employee);

	void delete(int id);

	List<Employee> getAll();

}
