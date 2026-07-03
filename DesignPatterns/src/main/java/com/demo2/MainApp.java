package com.demo2;
 
public class MainApp
{
	public static void main(String[] args) {
		Service bankService = new BankServiceImpl("Savings");
		
		ServiceConsumer consumer = new ServiceConsumer(bankService);
		
		Service clonedService = consumer.cloneService();
		System.out.println(clonedService.performService("deposit")); // Output: Deposit operation performed for type: Savings
	}
 
}