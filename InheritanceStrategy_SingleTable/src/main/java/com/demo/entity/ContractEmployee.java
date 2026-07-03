package com.demo.entity;
 
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
 
@Entity
@Table(name = "contract_employees1")
@DiscriminatorValue("contract")
public class ContractEmployee extends Employee 
{
	private double hourlyRate;
	private int contractDuration; // in months
 
	public ContractEmployee(int id, String name, String email, EmpAddress address, double hourlyRate,
			int contractDuration) {
		super(id, name, email, address);
		this.hourlyRate = hourlyRate;
		this.contractDuration = contractDuration;
	}
 
	public ContractEmployee(String name, String email, EmpAddress address, double hourlyRate, int contractDuration) {
		super(name, email, address);
		this.hourlyRate = hourlyRate;
		this.contractDuration = contractDuration;
	}
 
	public ContractEmployee() {
		super();
	}
 
	public double getHourlyRate() {
		return hourlyRate;
	}
 
	public void setHourlyRate(double hourlyRate) {
		this.hourlyRate = hourlyRate;
	}
 
	public int getContractDuration() {
		return contractDuration;
	}
 
	public void setContractDuration(int contractDuration) {
		this.contractDuration = contractDuration;
	}

 
}