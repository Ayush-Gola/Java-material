package com.demo.service;
 
import java.util.List;
 
import com.demo.dao.EmployeeDao;
import com.demo.dao.EmployeeDaoImpl;
import com.demo.entity.Employee;
 
public class EmployeeServiceImpl implements EmployeeService
{
 
	static EmployeeDao employeeDao =null;;
	public EmployeeServiceImpl() {
		employeeDao = new EmployeeDaoImpl();
	}
 
	@Override
	public Employee addEmployee(Employee employee) {
		if (employee != null) {
			return employeeDao.add(employee);
		}
		return null;
	}
 
	@Override
	public Employee getEmployeeById(int id) {
		if (id == 0)
			return null;
		Employee employee = employeeDao.getById(id);
		if (employee != null)
			return employee;
		return null;
	}
 
	@Override
	public void updateEmployee(Employee employee) {
		// TODO Auto-generated method stub
 
	}
 
	@Override
	public void deleteEmployee(int id) {
		// TODO Auto-generated method stub
 
	}
 
	@Override
	public List<Employee> getAllEmployees() {
		return employeeDao.getAll();
	}
 
}
 