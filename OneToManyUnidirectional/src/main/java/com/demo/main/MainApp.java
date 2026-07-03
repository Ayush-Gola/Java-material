package com.demo.main;
 
import java.util.Scanner;
 
import com.demo.entity.Address;
import com.demo.entity.Employee;
import com.demo.service.EmployeeService;
import com.demo.service.EmployeeServiceImpl;
 
public class MainApp
{
	public static void main(String[] args) {
		EmployeeService employeeService = new EmployeeServiceImpl();
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Welcome to the Employee Management System");
		System.out.println("1. Add Employee");
		System.out.println("2. Get Employee by ID");
		System.out.println("3. Update Employee");
		System.out.println("4. Delete Employee");	
		System.out.println("5. Get All Employees");
		System.out.println("6. Exit");
		String continueChoice ="No";
		do
		{
			System.out.println("Please choose an option:");
		int choice = scanner.nextInt();
		
		switch (choice) {
		case 1:
			// Code to add employee
//			System.out.println("Adding Employee...");
//			System.out.println("Please enter employee details:");
//			System.out.println("Name: ");
//			String name = scanner.nextLine();
//			System.out.println("Department: ");
//			String department = scanner.nextLine();
//			System.out.println("Salary: ");
//			double salary = scanner.nextDouble();
//			System.out.println("Street: ");
//			String street = scanner.next();
//			System.out.println("City: ");
//			String city = scanner.next();
//			System.out.println("State: ");
//			String state = scanner.next();
//			System.out.println("Zip Code: ");
//			String zipcode = scanner.next();
			
			//Address address = new Address(street, city, state, zipcode);
			//Employee employee = new Employee(name, department, salary, address);
			
			//Address address = new Address("123 Main St", "Springfield", "IL", "62701");
			//Employee employee = new Employee("John Doe", "Engineering", 75000.00, address);
			
			//Address address = new Address("MK Gandhi Road", "Bangalore", "Karnataka", "560001");
			//Employee employee = new Employee("Ravi Kumar", "IT", 60000.00, address);
			
			Address address = new Address("123 Elm St", "SpringValley", "KJ", "62701");
			Employee employee = new Employee("Alice Smith", "HR", 80000.00, address);
			
			Employee saved = employeeService.addEmployee(employee);
			System.out.println("Employee added successfully. "+"\nEmployee ID: " + saved.getId() +
                    ", Name: " + saved.getName() +
                    ", Department: " + saved.getDepartment() +
                    ", Salary: " + saved.getSalary() +
                    ",\n Address: " + saved.getAddress().getStreet() + ", " +
                    saved.getAddress().getCity() + ", " +
                    saved.getAddress().getState() + ", " +
                    saved.getAddress().getZipCode() );
			
			
			
			break;
		case 2:
			// Code to get employee by ID
			System.out.println("Getting Employee by ID...");
			System.out.println("Please enter employee ID: ");
			int id = scanner.nextInt();
			Employee employeeById = employeeService.getEmployeeById(id);
			if (employeeById != null) {
				System.out.println("Employee found: " + "ID: " + employeeById.getId() + ", Name: "
						+ employeeById.getName() + ", Department: " + employeeById.getDepartment() + ", Salary: "
						+ employeeById.getSalary() + ",\n Address: " + employeeById.getAddress().getStreet() + ", "
						+ employeeById.getAddress().getCity() + ", " + employeeById.getAddress().getState() + ", "
						+ employeeById.getAddress().getZipCode());
			} else {
				System.out.println("Employee not found with ID: " + id);
			}
			break;
		case 3:
			// Code to update employee
			System.out.println("Updating Employee...");
			break;
		case 4:
			// Code to delete employee
			System.out.println("Deleting Employee...");
			break;
		case 5:
			// Code to get all employees
			System.out.println("Getting All Employees...");
			employeeService.getAllEmployees().forEach(emp -> {
				System.out.println("Employee ID: " + emp.getId() + ", Name: " + emp.getName() + ", Department: "
						+ emp.getDepartment() + ", Salary: " + emp.getSalary() + ",\n Address: "
						+ ((Address) emp.getAddress()).getStreet() + ", " + ((Address) emp.getAddress()).getCity() + ", "
						+ ((Address) emp.getAddress()).getState() + ", " + ((Address) emp.getAddress()).getZipCode());
			});
			break;
		case 6:
			System.out.println("Exiting the application.");
			scanner.close();
			return;
		default:
			System.out.println("Invalid choice. Please try again.");
		}
		
		System.out.println("Do you want to continue? (yes/no) ");
		 continueChoice = scanner.next();
		
	} while (continueChoice.equalsIgnoreCase("yes"));
 
	System.out.println("Thank you for using the Employee Management System. Goodbye!");
	scanner.close();
}
 
}
 