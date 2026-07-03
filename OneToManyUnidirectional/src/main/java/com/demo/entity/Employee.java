package com.demo.entity;
 
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
 
@Entity
@Table(name="employee_otmuni")
public class Employee 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String managerName;
	private double salary;
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "address_id" , referencedColumnName = "address_id")
	private Address address;
	public Employee() {
	}
	public Employee(int id, String name, String managerName, double salary, Address address) {
		this.id = id;
		this.name = name;
		this.managerName = managerName;
		this.salary = salary;
		this.address = address;
	}
	public Employee(String name, String managerName, double salary, Address address) {
		this.name = name;
		this.managerName = managerName;
		this.salary = salary;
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
 
	public String getDepartment() {
		return managerName;
	}
 
	public void setDepartment(String managerName) {
		this.managerName = managerName;
	}
 
	public double getSalary() {
		return salary;
	}
 
	public void setSalary(double salary) {
		this.salary = salary;
	}
 
	public Address getAddress() {
		return address;
	}
 
	public void setAddress(Address address) {
		this.address = address;
	}
 
	@Override
	public String toString() {
		return "\n Employee [id=" + id + ", name=" + name + ", managerName=" + managerName + ", salary=" + salary + ""
                + ", address=" + address + "]";
	}

 
}