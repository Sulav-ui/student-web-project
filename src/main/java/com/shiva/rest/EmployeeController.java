package com.shiva.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shiva.entity.Employee;
import com.shiva.model.EmployeeDTO;
import com.shiva.service.impl.EmployeeServiceImpl;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

	@Autowired
	private EmployeeServiceImpl empService;
	
	@PostMapping("/insert")
	public EmployeeDTO  createEmployee(@RequestBody  EmployeeDTO empDto)
	{
		EmployeeDTO saveEmployee = empService.saveEmployee(empDto);
		return saveEmployee;
	}
	
	@GetMapping("/fetch")
	public List<Employee> getAllEmployeess()
	{
		
		return empService.viewAllEmployees();
	}
	
	@DeleteMapping("/delete/{eno}")
	public void deleteEmployeeInfo(@PathVariable("eno") long eno)
	{
		empService.softDeleted(eno);
	}
	
	@GetMapping("/fetch/{eno}")
	public Employee getEmployeeInfo(@PathVariable("eno")   Long eno)
	{
		
		return empService.viewEmployee(eno);
	}
	
	
	
	
	
	
	
}
