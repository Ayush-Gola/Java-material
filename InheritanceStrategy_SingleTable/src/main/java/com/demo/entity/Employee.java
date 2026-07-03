package com.demo.entity;
 
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
 
@Table(name = "employees1")
@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "employee_type", discriminatorType = DiscriminatorType.STRING)
public class Employee 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String email;
	@Embedded
	private EmpAddress address;
	public Employee(int id, String name, String email, EmpAddress address) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.address = address;
	}
 
	public Employee() {
		// TODO Auto-generated constructor stub
	}
 
	public Employee(String name, String email, EmpAddress address) {
		super();
		this.name = name;
		this.email = email;
		this.address = address;
	}
 
	public int getId() {
		return id;
	}
 
	public void setId(int id) {
		this.id = id;
	}
 
	public String getName() {
		return name;
	}
 
	public void setName(String name) {
		this.name = name;
	}
 
	public String getEmail() {
		return email;
	}
 
	public void setEmail(String email) {
		this.email = email;
	}
 
	public EmpAddress getAddress() {
		return address;
	}
 
	public void setAddress(EmpAddress address) {
		this.address = address;
	}
 
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", email=" + email + ", address=" + address + "]";
	}
}