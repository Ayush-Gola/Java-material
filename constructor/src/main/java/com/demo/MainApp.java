package com.demo;
 
import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
 
public class MainApp 
{
	public static void main(String[] args)
	{
		//BeanFactory beanFactory = new ClassPathXmlApplicationContext("config.xml");
		ApplicationContext context= new ClassPathXmlApplicationContext("config.xml");
		System.out.println("BeanFactory loaded successfully. You can now retrieve beans from it.");
		//Employee emp =  context.getBean("employee", Employee.class);
		//System.out.println(emp);
		//to check circular dependency
		//Car car = context.getBean("car", Car.class);
		//System.out.println("Car bean created: " + car);
			}
 
}