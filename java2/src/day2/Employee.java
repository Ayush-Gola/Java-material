package day2;

import java.time.LocalDate;
import java.util.*;

class Employee {
    private String name;
    private LocalDate joiningDate;

    public Employee(String name, LocalDate joiningDate) {
        this.name = name;
        this.joiningDate = joiningDate;
    }

    public String getName() {
        return name;
    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public static int compareByDate(Employee e1, Employee e2) {
        return e1.getJoiningDate().compareTo(e2.getJoiningDate());
    }

    @Override
    public String toString() {
        return name + " - " + joiningDate;
    }
}
class EmployeeSorter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine(); 

        List<Employee> employees = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String[] input = sc.nextLine().split(" ");
            String name = input[0];
            LocalDate date = LocalDate.parse(input[1]);
            employees.add(new Employee(name, date));
        }

        employees.sort(Employee::compareByDate);

        for (Employee e : employees) {
            System.out.println(e);
        }
    }
}
