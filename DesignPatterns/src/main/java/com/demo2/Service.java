package com.demo2;
 
public interface Service
{
	/**
	 * This method performs a service operation.
	 *
	 * @return A string indicating the result of the operation.
	 */
	String performService(String operationType);
	
	Service clone(); // Method to clone the Service object
 
}
 