package com.demo.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
 
@Entity
@Table(name = "permanent_employees1")
@DiscriminatorValue("permanent")
public class PermanentEmployee extends Employee 
{
	private double annualSalary;
	private String benefits;
 
	public PermanentEmployee(int id, String name, String email, EmpAddress address, double annualSalary, String benefits) {
		super(id, name, email, address);
		this.annualSalary = annualSalary;
		this.benefits = benefits;
	}
 
	public PermanentEmployee(String name, String email, EmpAddress address, double annualSalary, String benefits) {
		super(name, email, address);
		this.annualSalary = annualSalary;
		this.benefits = benefits;
	}
 
	public PermanentEmployee() {
		super();
	}
 
	public double getAnnualSalary() {
		return annualSalary;
	}
 
	public void setAnnualSalary(double annualSalary) {
		this.annualSalary = annualSalary;
	}
 
	public String getBenefits() {
		return benefits;
	}
 
	public void setBenefits(String benefits) {
		this.benefits = benefits;
	}
 
}