package com.lucky.demo;

import org.springframework.web.bind.annotation.*;

@RestController
public class EmployeeController {

	private final EmployeeManager employeeManager;

	public EmployeeController(EmployeeManager employeeManager) {
		this.employeeManager = employeeManager;
	}

	@GetMapping("/employees")
	public Employees getAllEmployees() {
		return employeeManager.getEmployees();
	}

	@PostMapping("/employees")
	public String addEmployee(@RequestBody Employee employee) {
		employeeManager.addEmployee(employee);
		return "Employee added successfully!";
	}
}
