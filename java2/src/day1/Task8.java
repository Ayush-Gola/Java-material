package day1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class Employee{
	String name;
	int score;
	public Employee(String name,int score) {
		this.name=name;
		this.score=score;
	}
	public String toString() {
		return this.name+" "+this.score;
	}
}
public class Task8 {
	public static void main(String[]args) {
		ArrayList<Employee>al=new ArrayList<>();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no of employees");
		int n=sc.nextInt();
		while(n>0) {
			System.out.println("Enter name");
			String na=sc.next();
			System.out.println("Enter score");
			int score=sc.nextInt();
			al.add(new Employee(na,score));
			n--;
		}
		System.out.println("print list?...y/n");
		String c=sc.next();
		if(c.equals("y")) {
			Collections.sort(al,new sortByScore());
			System.out.println(al);
		}
	}
}
class sortByScore implements Comparator<Employee>{

	public int compare(Employee o1, Employee o2) {
		return o2.score-o1.score;
	}
	
}
