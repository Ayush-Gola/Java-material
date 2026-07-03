package day2;

import java.util.*;
import java.util.function.BiFunction;

class Student {
    String name;
    String course;

    public Student(String name, String course) {
        this.name = name;
        this.course = course;
    }

    public String toString() {
        return "Student{name='" + name + "', course='" + course + "'}";
    }
}

public class StudentEnrollmentSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        List<Student> studentList = new ArrayList<>();

        BiFunction<String, String, Student> studentCreator = Student::new;

        for (int i = 0; i < n; i++) {
            String[] input = sc.nextLine().split(" ");
            String name = input[0];
            String course = input[1];

            Student s = studentCreator.apply(name, course);
            studentList.add(s);
        }

        for (Student s : studentList) {
            System.out.println(s);
        }
    }
}

