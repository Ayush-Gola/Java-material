package com.demo;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Employee {
    private int id;
    private String name;

    @Autowired
    private Address address;

    private List<String> projects;
    private Set<String> skills;
    private Map<String, String> impDetails;

    public Employee() {
        System.out.println("Employee bean created");
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }

    public List<String> getProjects() { return projects; }
    public void setProjects(List<String> projects) { this.projects = projects; }

    public Set<String> getSkills() { return skills; }
    public void setSkills(Set<String> skills) { this.skills = skills; }

    public Map<String, String> getImpDetails() { return impDetails; }
    public void setImpDetails(Map<String, String> impDetails) { this.impDetails = impDetails; }
}
