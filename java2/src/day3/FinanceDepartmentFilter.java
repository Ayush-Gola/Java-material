package day3;

import java.util.*;
import java.util.stream.*;

class Employee {
    int id;
    String name;
    String department;
    int salary;

    public Employee(int id, String name, String department, int salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
}

public class FinanceDepartmentFilter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        List<Employee> employees = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String[] parts = sc.nextLine().split(" ");
            int id = Integer.parseInt(parts[0]);
            String name = parts[1];
            String department = parts[2];
            int salary = Integer.parseInt(parts[3]);
            employees.add(new Employee(id, name, department, salary));
        }

        employees.stream()
                .filter(emp -> emp.department.equalsIgnoreCase("Finance"))
                .sorted((e1, e2) -> Integer.compare(e2.salary, e1.salary)) // descending order
                .map(emp -> emp.name)
                .forEach(System.out::println);
    }
}

