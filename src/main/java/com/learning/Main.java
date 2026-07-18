package com.learning;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.learning.model.Employee;

public class Main {

	public static void main(String[] args) {
		
		// this line create beans if beans has been defined in xml file.
		ApplicationContext ioc = new ClassPathXmlApplicationContext("application-context.xml");
		
		System.out.println("--------------------------------");
		
		Employee e = ioc.getBean("emp1", Employee.class);
		System.out.println(e);
		
		Employee e1 = ioc.getBean("emp2", Employee.class);
		System.out.println(e1);
		
		
	}

}
