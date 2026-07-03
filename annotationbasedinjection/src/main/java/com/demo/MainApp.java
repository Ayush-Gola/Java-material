package com.demo;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");

        System.out.println("IOC container loaded successfully. You can now retrieve beans from it.");

        Employee emp = context.getBean("employee", Employee.class);

        emp.setId(101);
        emp.setName("John Doe");

        Address addr = context.getBean("address", Address.class);
        addr.setCity("New York");
        addr.setState("NY");

        emp.setAddress(addr);
        emp.setProjects(List.of("Project A", "Project B"));
        emp.setSkills(Set.of("Java", "Spring", "Hibernate"));
        emp.setImpDetails(Map.of("Manager", "Jane Smith", "HR", "Mike Johnson"));

        System.out.println(emp.getId() + " " + emp.getName() + 
                           "\n" + emp.getAddress() + 
                           "\nProjects: " + emp.getProjects() + 
                           "\nSkills: " + emp.getSkills() + 
                           "\nImportant Details: " + emp.getImpDetails());
    }
}
