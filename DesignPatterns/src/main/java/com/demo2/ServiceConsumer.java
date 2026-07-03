package com.demo2;
 
public class ServiceConsumer
{
	private Service service;
	
	public ServiceConsumer(Service service)
	{
		this.service = service;
	}
	
	//method to clone Service
	public Service cloneService()
	{
		return service.clone();
	}
 
}