package com.employee.service;

import java.util.List;

import com.employee.entity.Employee;

public interface EmployeeService {

    List<Employee> getAllEmployees();

    Employee getEmployeeById(Long id);

    Employee updateEmployee(Long id, Employee employee);

    void deleteEmployee(Long id);

	Employee saveEmployee(Employee employee);
}