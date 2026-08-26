package com.learning.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Component
public class Employee {
	
	private int id=1;
	private String name= "Nitish", gender= "Male";
	private int salary= 25000;
	
	
	private Address address;
	
	public Employee() {
		System.out.println("injection ");
	}
	
	public void setName(String name) {
		this.name = name;
		System.out.println("injection through setters");
	}
//	@Autowired   // auto wiring(type-setter)for dependency injection
	public void setAddress(Address address) {
		this.address = address;
		System.out.println("address injection through setters");
	}
	@Autowired  // auto wiring(type-constructor)
	public Employee( Address address) {
		this.address = address;
		System.out.println("injection through parametrized constructor");
	}
	
	

}
