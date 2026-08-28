package com.learning.repo;

import java.util.List;

import com.learning.model.Employee;

public interface EmployeeDao {
		
		public List<Employee> getAllEmp();
		public int saveEmployee(Employee e );
		public int updateEmployee(Employee e);
		public int deleteEmployee(Employee e);


	}


