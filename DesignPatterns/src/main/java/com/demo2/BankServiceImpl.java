package com.demo2;
 
public class BankServiceImpl implements Service
{
 
	private String type;
 
	public BankServiceImpl(String type) {
		this.type = type;
	}
 
	@Override
	public String performService(String operationType)
	{
		if ("deposit".equalsIgnoreCase(operationType))
			return "Deposit operation performed for type from BankServiceImpl: " + type;
		else if ("withdraw".equalsIgnoreCase(operationType))
			return "Withdraw operation performed for type from BankServiceImpl: " + type;
		else
			return "Unknown operation type: " + operationType;
 
	}
	
	@Override
	public Service clone()
	{
		return new BankServiceImpl(this.type);
	}
 
}
 