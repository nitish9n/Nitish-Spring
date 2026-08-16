package com.learning.model;


public class Address {
	
	private String city, state;

	public Address(String city, String state) {
		super();
		this.city = city;
		this.state = state;
		System.out.println(" Address constructor with 2 args");
	}

	public Address() {
		super();
		System.out.println("Address-no args constructor");

	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
		System.out.println("setCity");
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
		System.out.println("setState");
	}

//	@Override
//	public String toString() {
//		return "Address [city=" + city + ", state=" + state + "]";
//	}
	
	
	
	

}
