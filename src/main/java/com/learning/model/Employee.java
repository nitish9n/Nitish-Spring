package com.learning.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Employee {
	
	private int id;
	private String name, gender;
	private int salary;
	
	private Address address;
	
	
	public Employee() {
		System.out.println("Employee-no arg constructor ");
	}

	
	
	
	

}
