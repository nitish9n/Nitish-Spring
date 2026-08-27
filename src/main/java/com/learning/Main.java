package com.learning;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.learning.model.Employee;
import com.learning.model.Address1;
import com.learning.model.Address2;

public class Main {

	public static void main(String[] args) {
		
		ApplicationContext ioc = new AnnotationConfigApplicationContext("com.learning");   // base package name
		
		System.out.println("--------------------------------");
		
		Employee e = ioc.getBean("employee", Employee.class);
		System.out.println(e);
		
		Address1 e1 = ioc.getBean( Address1.class);
		System.out.println(e1);
		Address2 e2 = ioc.getBean( Address2.class);
		System.out.println(e2);
		
		
		
		
	}

}
