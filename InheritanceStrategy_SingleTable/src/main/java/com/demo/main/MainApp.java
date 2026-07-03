package com.demo.main;
 
import com.demo.entity.EmpAddress;

import com.demo.entity.ContractEmployee;

import com.demo.entity.PermanentEmployee;

import com.demo.util.DBConnection;
 
import jakarta.persistence.EntityManager;
 
public class MainApp

{

	public static void main(String[] args) {

		EntityManager entityManager = DBConnection.getEntityManager();

		entityManager.getTransaction().begin();

		// Create EmpAddress

		EmpAddress address1 = new EmpAddress("123 Main St", "Springfield", "IL", "62701");

		EmpAddress address2 = new EmpAddress("456 Elm St", "Pune", "MH", "62702");	

		EmpAddress address3 = new EmpAddress("789 Oak St", "Mumbai", "MH", "62703");

		EmpAddress address4 = new EmpAddress("101 Pine St", "Silicon Valley", "US", "62704");

		EmpAddress address5 = new EmpAddress("202 Maple St", "Shanghai", "China", "62705");

		EmpAddress address6 = new EmpAddress("303 Cedar St", "Otowa", "Japan", "62706");

		// Create Permanent Employee

		PermanentEmployee pemp1= new PermanentEmployee("John","john@gmail.com", address1, 60000, "Health Insurance");

		PermanentEmployee pemp2= new PermanentEmployee("Lisa","lisa@gmail.com", address2, 80000, "Family Health Insurance");

		PermanentEmployee pemp3= new PermanentEmployee("Mary","mary@gmail.com", address3, 50000, "Family Health Insurance");

		// Persist Employees

		entityManager.persist(pemp1);

		entityManager.persist(pemp2);

		entityManager.persist(pemp3);

		//Contract Employee

		ContractEmployee cemp1= new ContractEmployee("Jenny", "jenny@gmail.com", address4, 2000, 9);

		ContractEmployee cemp2= new ContractEmployee("Jack", "jack@gmail.com", address5, 3000, 5);

		ContractEmployee cemp3= new ContractEmployee("Sam", "sam@gmail.com", address6, 5000, 10);

		// Persist Contract Employees

		entityManager.persist(cemp1);

		entityManager.persist(cemp2);

		entityManager.persist(cemp3);

		entityManager.getTransaction().commit();

		entityManager.close();

		System.out.println("Data persisted successfully!");
 
		

 
	}
 
}

 