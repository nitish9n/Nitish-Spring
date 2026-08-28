package com.learning;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.learning.configuration.AppConfig;
import com.learning.model.Employee;
import com.learning.repo.EmployeeDao;
import com.learning.repo.EmployeeDaoImpl;

public class Main {

	public static void main(String[] args) {
		
		ApplicationContext app = new AnnotationConfigApplicationContext(AppConfig.class);
		EmployeeDao edao = app.getBean(EmployeeDaoImpl.class);
		Employee emp = new Employee( 4, "Nitish", "Male", 25000);
    	edao.saveEmployee(emp);
    	System.out.println("save successfully");

//		emp = new Employee(6, "Arjun", 70_000);
//    	edao.updateEmployee(emp);
//    	System.out.println("updated successfully");

//    	edao.deleteEmployee(emp);
//		List<Employee> allEmp=edao.getAllEmp();
//		
//		for (Employee employee : allEmp) {
//			System.out.println(employee);
//		}
		System.out.println("updated successfully");

		
		
		
		
	}

}
