package com.demo.main;
 
import java.util.Scanner;
 
import com.demo.entity.Employee;
import com.demo.service.EmployeeService;
import com.demo.service.EmployeeServiceImpl;
 
public class MainApp
{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Welcome to Employee Management System");
		System.out.println("Please select an option:");
		System.out.println("1. Add Employee");
		System.out.println("2. Get Employee by ID");
		System.out.println("3. Update Employee");
		System.out.println("4. Delete Employee");
		System.out.println("5. Get All Employees");
		System.out.println("6. Exit");
 
		EmployeeService employeeService = new EmployeeServiceImpl();
 
		while (true) {
			System.out.print("Enter your choice: ");
			int choice = scanner.nextInt();
			scanner.nextLine(); // Consume newline character
 
			switch (choice) {
			case 1:
				System.out.print("Enter Employee Name: ");
				String name = scanner.nextLine();
				System.out.print("Enter Employee City: ");
				String city = scanner.nextLine();
				System.out.print("Enter Employee Salary: ");
				double salary = scanner.nextDouble();
				Employee e = employeeService.saveEmployee(new Employee(name, city, salary));
				System.out.println("Employee added successfully. "+e);
				break;
			case 2:
				System.out.print("Enter Employee ID: ");
				int id = scanner.nextInt();
				Employee employee = employeeService.getEmployeeById(id);
				if (employee != null)
					System.out.println("Employee Details: " + employee);
				else
					System.out.println("Employee not found.");
				break;
			case 3:
				// Update logic can be implemented here
				System.out.println("Update functionality is not implemented yet.");
				break;
			case 4:
				// Delete logic can be implemented here
				System.out.println("Delete functionality is not implemented yet.");
				break;
			case 5:
				System.out.println("List of All Employees:");
				employeeService.getAllEmployees().forEach(System.out::println);
				break;
			case 6:
				System.out.println("Exiting...");
				scanner.close();
				return;
			default:
				System.out.println("Invalid choice. Please try again.");
			}
		}
 
 
	}
}