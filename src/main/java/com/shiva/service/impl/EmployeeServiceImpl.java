package com.shiva.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shiva.entity.Employee;
import com.shiva.exception.ResourceNotFoundException;
import com.shiva.model.EmployeeDTO;
import com.shiva.repo.EmployeeRepository;
import com.shiva.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public EmployeeDTO saveEmployee(EmployeeDTO dto) {
		// TODO Auto-generated method stub
		Employee emp = new Employee();
		emp.setFirstName(dto.getFirstName());
		emp.setLastName(dto.getLastName());
		emp.setEmail(dto.getEmail());

		emp.setDeleted(false);

		boolean message = employeeRepository.existsByEmail(emp.getEmail());
		Employee saveEnt = null;
		if (!message) {
			saveEnt = employeeRepository.save(emp);

		} else {
			throw new DuplicateRecordExist("Duplicate Email exist");
		}
		EmployeeDTO empdto = new EmployeeDTO();
		empdto.setFirstName(saveEnt.getFirstName());
		empdto.setLastName(saveEnt.getLastName());
		empdto.setEmail(saveEnt.getEmail());

		return empdto;
	}

	@Override
	public List<Employee> viewAllEmployees() {
		// TODO Auto-generated method stub
		return employeeRepository.fetchAllActiveRecords();
	}

	@Override
	public Employee viewEmployee(long eno) {
		// TODO Auto-generated method stub
		Employee emp = employeeRepository.fetchSpecificEmployee(eno)
				.orElseThrow(() -> new ResourceNotFoundException("Record is not Exist" + eno));
		return emp;
	}

	@Override
	public void softDeleted(long eno) {
		// TODO Auto-generated method stub
		Employee emp = employeeRepository.fetchSpecificEmployee(eno)
				.orElseThrow(() -> new ResourceNotFoundException("Record is not Exist" + eno));

		emp.setDeleted(true);
		employeeRepository.save(emp);

		System.out.println("Record deleted success fully");

	}

}
