package com.demo;
 
public class BankService
{
	private static BankService instance = null;
	
	private String bankName;
	
	private BankService()
	{
		System.out.println("BankService constructor called");
	}
	
	public static BankService getInstance()
	{
		if (instance == null)
			instance = new BankService();		
		return instance;
	}
 
	public String getBankName() {
		return bankName;
	}
 
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
 
}
 