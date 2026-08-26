package com.learning;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.learning.model.Employee;
import com.learning.model.Address;

public class Main {

	public static void main(String[] args) {
		
		ApplicationContext ioc = new AnnotationConfigApplicationContext("com.learning");   // base package name
		
		System.out.println("--------------------------------");
		
		Employee e = ioc.getBean("employee", Employee.class);
		System.out.println(e);
		
		Address e1 = ioc.getBean("address", Address.class);
		System.out.println(e1);
		
		
		
		
	}

}
