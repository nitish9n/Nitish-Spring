package com.learning;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.learning.model.Address;
import com.learning.model.Employee;

public class Lookup {

	public static void main(String[] args) {
		
		ApplicationContext ioc1 = new ClassPathXmlApplicationContext("lookup.xml");
		Employee e1= ioc1.getBean("emp2", Employee.class);
		System.out.println(e1);
		
		e1.setAddress(e1.applyAddress());  // whenever we call applyAddress, new bean of address(different hashcode) will be generated
		System.out.println(e1);
		
		Address a1 = e1.applyAddress();
		System.out.println(a1); 
		
	}

}
