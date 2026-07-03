package com.demo.dao;
 
import java.util.List;
import java.util.Optional;

import com.demo.entity.Employee;
import com.demo.util.DBUtil;
 
import jakarta.persistence.EntityManager;
 
public class EmployeeDaoImpl implements EmployeeDao
{
	static EntityManager entityManager=null;
 
	public EmployeeDaoImpl() {
		entityManager = DBUtil.getEntityManager();
	}
 
	public void beginTransaction() {
		if (!entityManager.getTransaction().isActive()) {
			entityManager.getTransaction().begin();
		}
	}
 
	public void commitTransaction() {
		if (entityManager.getTransaction().isActive()) {
			entityManager.getTransaction().commit();
		}
	}
 
	@Override
	public Employee getById(int id) {
		beginTransaction();
		Employee employee = entityManager.find(Employee.class, id);
		commitTransaction();
		return employee;
	}
 
	@Override
	public Employee add(Employee employee) 
	{
		beginTransaction();
		entityManager.persist(employee);
		commitTransaction();
		return employee;
 
	}
 
	@Override
	public void update(Employee employee) {
		beginTransaction();
		Optional<Employee> optional = Optional.ofNullable(entityManager.find(Employee.class, employee.getId()));
		optional.ifPresent(existing -> {
			existing.setName(employee.getName());
			existing.setDepartment(employee.getDepartment());
			existing.setSalary(employee.getSalary());
			existing.setAddress(employee.getAddress());
			entityManager.merge(existing);
		});
		commitTransaction();
 
	}
 
	@Override
	public void delete(int id) {
		beginTransaction();
		Optional<Employee> optional = Optional.ofNullable(entityManager.find(Employee.class, id));
		optional.ifPresent(entityManager::remove);
		commitTransaction();

 
	}
 
	@Override
	public List<Employee> getAll() {
		beginTransaction();
		List<Employee> employees = entityManager.createQuery("SELECT e FROM Employee e", Employee.class)
				.getResultList();
		commitTransaction();
		return employees;
	}
 
}