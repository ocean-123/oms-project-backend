package com.example.storedata.service;

import com.example.storedata.model.entity.Employee;


import java.util.List;

public interface EmployeeService {
     Employee createEmployee(Employee employee);

     List<Employee> getAllEmployees();

     Employee getEmployeeById(Long id);

     List<Employee> getActiveEmployees();

     List<Employee> searchEmployeesByName(String name);

     Employee updateEmployee(Long id, Employee employee);

    void deleteEmployee(Long id);
}
