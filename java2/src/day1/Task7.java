package day1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class Stu implements Comparable<Stu>{
	String name;
	int rollNo;
	public Stu(String name,int rollNo) {
		this.name=name;
		this.rollNo=rollNo;
	}
	public int compareTo(Stu o) {
		return this.name.compareTo(o.name);
	}
	public String toString() {
		return this.name +" "+this.rollNo;
	}
	
}
public class Task7 {
	public static void main(String[]args) {
		ArrayList<Stu>Students=new ArrayList<>();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no of students");
		int n=sc.nextInt();
		while(n>0) {
			System.out.println("Enter name");
			String na=sc.next();
			System.out.println("Enter rollno");
			int rollno=sc.nextInt();
			Students.add(new Stu(na,rollno));
			n--;
		}
		System.out.println("print list?...y/n");
		String c=sc.next();
		if(c.equals("y")) {
			Collections.sort(Students);
			System.out.println(Students);
		}
	}
}
