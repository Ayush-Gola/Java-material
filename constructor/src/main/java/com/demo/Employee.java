package com.demo;
 
import java.util.List;
import java.util.Map;
import java.util.Set;
 
public class Employee 
{
	private int id;
	private String name;
	private Address address ;
	private List<String> projects;
	private Set<String> skills;
	private Map<String, String> impDetails;
	public Employee(int id, String name, Address address, List<String> projects, Set<String> skills,
			Map<String, String> impDetails) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
		this.projects = projects;
		this.skills = skills;
		this.impDetails = impDetails;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", address=" + address + ", projects=" + projects + ", skills="
				+ skills + ", impDetails=" + impDetails + "]";
	}

 
}