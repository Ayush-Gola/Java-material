package day2;

import java.util.Scanner;

public class FlightBooking implements Bookable {
	public void book() {
		System.out.println("Flight booking confirmed");
	}
	
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your command");
		String s=sc.nextLine();
		FlightBooking b=new FlightBooking();
		
		if(s.equals("flight")) {
			
			b.book();
		}
		else if(s.equals("generic")) {
			b.hello();
		}
	}
	public  void hello() {
		Bookable.super.book();
	}
}
