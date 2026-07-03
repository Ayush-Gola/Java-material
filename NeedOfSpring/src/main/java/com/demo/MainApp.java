package com.demo;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        BeanFactory beanFactory = new ClassPathXmlApplicationContext("config.xml");

        System.out.println("BeanFactory loaded successfully. You can now retrieve beans from it.");

        SimCard simCard = beanFactory.getBean("simCard", SimCard.class);
        simCard.call();
        simCard.data();
        simCard.sms();
    }
}
