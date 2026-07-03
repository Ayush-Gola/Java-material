package day1;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Task5 {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no of operations");
		int op=sc.nextInt();
		Set<String>subs=new TreeSet<>();
		
		while(op>0) {
			System.out.println("Enter command");
			String command=sc.next();
			if(command.equals("subscribe")) {
				System.out.println("Enter your email");
				String email=sc.next();
				subs.add(email);
			}
			else if(command.equals("unsubscribe")) {
				System.out.println("Enter your email");
				String email=sc.next();
				subs.remove(email);
			}
			else if(command.equals("check")) {
				System.out.println("Enter your email");
				String email=sc.next();
				if(subs.contains(email)) {
					System.out.println("Yes");
				}
				else {
					System.out.println("No");
				}
			}
			else if(command.equals("list")) {
				System.out.println(subs);
			}
			op--;
		}
	}
}
