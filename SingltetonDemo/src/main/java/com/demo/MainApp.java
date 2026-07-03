package com.demo;
 
public class MainApp
{
	public static void main(String[] args) {
		BankService service= BankService.getInstance();
		
		service.setBankName("ABC Bank");
		System.out.println("Bank Name: " + service.getBankName());
		
		BankService service2 = BankService.getInstance();
		System.out.println("Bank Name from service2: " + service2.getBankName());
		
		System.out.println("Are both service instances equal? " + (service == service2));
		//hashcode
		System.out.println("Service1 HashCode: " + service.hashCode());
		System.out.println("Service2 HashCode: " + service2.hashCode());
	}
 
}