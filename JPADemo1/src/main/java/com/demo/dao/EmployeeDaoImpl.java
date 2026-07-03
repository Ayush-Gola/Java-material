package com.demo.dao;

import java.util.List;
import com.demo.entity.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class EmployeeDaoImpl implements EmployeeDao {

    private EntityManagerFactory emf;

    public EmployeeDaoImpl() {
        emf = Persistence.createEntityManagerFactory("employee_pu");
    }

    @Override
    public Employee save(Employee employee) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(employee);
            tx.commit();
        } finally {
            em.close();
        }
        return employee;
    }

    @Override
    public Employee getById(int id) {
        EntityManager em = emf.createEntityManager();
        Employee employee = em.find(Employee.class, id);
        em.close();
        return employee;
    }

    @Override
    public String delete(int id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        String msg = "";
        try {
            tx.begin();
            Employee emp = em.find(Employee.class, id);
            if (emp != null) {
                em.remove(emp);
                msg = "Employee deleted successfully";
            } else {
                msg = "Employee not found";
            }
            tx.commit();
        } finally {
            em.close();
        }
        return msg;
    }

    @Override
    public List<Employee> getAllEmployees() {
        EntityManager em = emf.createEntityManager();
        List<Employee> list = em.createQuery("from Employee", Employee.class).getResultList();
        em.close();
        return list;
    }

    @Override
    public Employee update(Employee employee) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        Employee updated = null;
        try {
            tx.begin();
            updated = em.merge(employee);
            tx.commit();
        } finally {
            em.close();
        }
        return updated;
    }

    @Override
    public List<Employee> getByCity(String city) {
        EntityManager em = emf.createEntityManager();
        List<Employee> list = em.createQuery("SELECT e FROM Employee e WHERE e.city = :city", Employee.class)
                                .setParameter("city", city)
                                .getResultList();
        em.close();
        return list;
    }

    @Override
    public List<Employee> getByName(String name) {
        EntityManager em = emf.createEntityManager();
        List<Employee> list = em.createQuery("SELECT e FROM Employee e WHERE e.name = :name", Employee.class)
                                .setParameter("name", name)
                                .getResultList();
        em.close();
        return list;
    }

    @Override
    public List<Employee> getBySalaryGreaterThan(double salary) {
        EntityManager em = emf.createEntityManager();
        List<Employee> list = em.createQuery("SELECT e FROM Employee e WHERE e.salary > :salary", Employee.class)
                                .setParameter("salary", salary)
                                .getResultList();
        em.close();
        return list;
    }

	@Override
	public List<Employee> getEmployeesByCity(String cityName) {
		// TODO Auto-generated method stub
		return null;
	}
}