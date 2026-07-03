package day1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

class Student{
	String name;
	int rollNo;
	public Student(String name,int rollNo) {
		this.name=name;
		this.rollNo=rollNo;
	}
	public String toString() {
		return this.name+" "+this.rollNo;
	}
}
public class Task2 {
	
	static Scanner sc=new Scanner (System.in);

	public static void main(String[]args) {
		ArrayList<Student>al=new ArrayList<>();
		while (true){
			System.out.println("what to perform");
			System.out.println("1 :add 2:delete 3:search by rollno  4:display 5:exit ");
			int ch=sc.nextInt();
			sc.nextLine();
			if(ch==5) {
				break;
			}
			switch(ch) {
			case 1:{
				addStudent(al);
				break;}
			case 2:{
				remove(al);
				break;
			}
			case 3:{
				search(al);
				break;
			}
			case 4:{
				display(al);
				break;}
			
			}
	}
	}
	public static void addStudent(ArrayList<Student> al) {
		System.out.println("Enter name");
		String name=sc.next();
		System.out.println("Enter rollno");
		int rollNo=sc.nextInt();
		al.add(new Student(name,rollNo));
	}
	public static void display(ArrayList<Student>al) {
		System.out.println(al);
	}
	public static void remove(ArrayList<Student>al) {
		System.out.println("enter name");
		String na=sc.next();
		Iterator<Student>i=al.iterator();
		while(i.hasNext()) {
			if(i.next().name.equals(na)) {
				i.remove();
			}
		}
	}
	public static void search(ArrayList<Student>al) {
		int p=0;
		System.out.println("enter rollno");
		int roll=sc.nextInt();
		Iterator<Student>i=al.iterator();
		while(i.hasNext()) {
			if(i.next().rollNo==roll) {
				p=1;
				break;
			}
		}
		if(p==1) {
			System.out.println("present");
		}
		else {
			System.out.println("Not present");
		}
	}
}
