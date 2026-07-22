package com.learning;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.learning.model.Employee;

public class Main {

	public static void main(String[] args) {
		
		
		ApplicationContext ioc = new ClassPathXmlApplicationContext("application-context.xml");
		
		System.out.println("--------------------------------");
		
		Employee e = ioc.getBean("emp1", Employee.class);
		System.out.println("injection through setters");

		System.out.println(e);
		
		System.out.println("------------------------------");
		
		Employee e2 = ioc.getBean("emp2", Employee.class);
		System.out.println("injection through constructor");
		System.out.println(e2);
		
		
	}

}
