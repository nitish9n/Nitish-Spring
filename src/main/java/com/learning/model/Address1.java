package com.learning.model;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Component(value = "add1")  // change name of the bean
public class Address1 implements AddInterface {
	
	private String state = "Noida", city = "UP";
}
