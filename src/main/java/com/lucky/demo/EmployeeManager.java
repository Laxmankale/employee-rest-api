package com.lucky.demo;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class EmployeeManager {

	private List<Employee> employeeList = new ArrayList<>();

	public EmployeeManager() {

		employeeList.add(new Employee("1", "John", "Doe", "john.doe@example.com", "Manager"));
		employeeList.add(new Employee("2", "Jane", "Smith", "jane.smith@example.com", "Developer"));
		employeeList.add(new Employee("3", "Mike", "Johnson", "mike.johnson@example.com", "Tester"));
	}

	public Employees getEmployees() {
		return new Employees(employeeList);
	}

	public void addEmployee(Employee employee) {
		employeeList.add(employee);
	}
}
