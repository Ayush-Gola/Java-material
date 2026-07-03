package com.demo.service;
 
import java.util.List;
 
import com.demo.dao.EmployeeDaoImpl;
import com.demo.entity.Employee;
 
public class EmployeeServiceImpl implements EmployeeService
{
	public static EmployeeDaoImpl employeeDao = null;
	
	public EmployeeServiceImpl()
	{
		employeeDao = new EmployeeDaoImpl();
	}
 
	@Override
	public Employee saveEmployee(Employee employee) {
		// TODO Auto-generated method stub
		return employeeDao.save(employee);
	}
 
	@Override
	public Employee getEmployeeById(int id) {
		// TODO Auto-generated method stub
		return employeeDao.getById(id);
	}
 
	@Override
	public void deleteEmployee(int id) {
		// TODO Auto-generated method stub
 
	}
 
	@Override
	public List<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
		return employeeDao.getAllEmployees();
	}
 
	@Override
	public Employee updateEmployee(Employee employee) {
		// TODO Auto-generated method stub
		return null;
	}
 
}
 