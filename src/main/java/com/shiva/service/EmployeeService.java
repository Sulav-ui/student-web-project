package com.shiva.service;

import java.util.List;

import com.shiva.entity.Employee;
import com.shiva.model.EmployeeDTO;

public interface EmployeeService {

	public EmployeeDTO  saveEmployee(EmployeeDTO dto);
	
	List<Employee> viewAllEmployees();
	
	Employee viewEmployee(long eno);
	
	void softDeleted(long eno);
}
