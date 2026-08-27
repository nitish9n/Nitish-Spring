package com.learning.model;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
//@Primary   // priorities in case of more dependencies
public class Address2  implements AddInterface{

	private String city= "Buxar", state = "Bihar";

	
	
}


