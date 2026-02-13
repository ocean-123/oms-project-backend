package com.example.storedata.service;

import com.example.storedata.model.entity.Employee;
import org.springframework.web.multipart.MultipartFile;


import java.util.List;

public interface EmployeeService {


     List<Employee> getAllEmployees();

     Employee getEmployeeById(Long id);

     List<Employee> getActiveEmployees();

     List<Employee> searchEmployeesByName(String name);

     Employee updateEmployee(Long id, Employee employee, MultipartFile profileImage);

     void deleteEmployee(Long id);

     byte[] getEmployeeImage(Long id);

     Employee createEmployee(Employee employee, MultipartFile profileImage);
}
