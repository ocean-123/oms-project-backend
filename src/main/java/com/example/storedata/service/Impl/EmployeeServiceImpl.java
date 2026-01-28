package com.example.storedata.service.Impl;

import com.example.storedata.model.entity.Employee;
import com.example.storedata.repo.EmployeeRepository;
import com.example.storedata.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepo;

    public Employee createEmployee(Employee employee) {
        employee.setStatus("ACTIVE");
        return employeeRepo.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepo.findAll();
    }

    public Employee getEmployeeById(Long id) {
        return employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    public List<Employee> getActiveEmployees() {
        return employeeRepo.findByStatus("ACTIVE");
    }

    public List<Employee> searchEmployeesByName(String name) {
        return employeeRepo.findByFullNameContainingIgnoreCase(name);
    }

    public Employee updateEmployee(Long id, Employee employeeDetails) {
        Employee employee = employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        employee.setEmployeeCode(employeeDetails.getEmployeeCode());
        employee.setFullName(employeeDetails.getFullName());
        employee.setEmail(employeeDetails.getEmail());
        employee.setPhone(employeeDetails.getPhone());
        employee.setDepartment(employeeDetails.getDepartment());
        employee.setDesignation(employeeDetails.getDesignation());
        employee.setJoinDate(employeeDetails.getJoinDate());
        employee.setAddress(employeeDetails.getAddress());
        employee.setStatus(employeeDetails.getStatus());
        employee.setProfileImage(employeeDetails.getProfileImage());

        return employeeRepo.save(employee);
    }

    public void deleteEmployee(Long id) {
        employeeRepo.deleteById(id);
    }
}
