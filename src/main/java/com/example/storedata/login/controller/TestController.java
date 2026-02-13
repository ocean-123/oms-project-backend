package com.example.storedata.login.controller;

import com.example.storedata.model.entity.Employee;

import com.example.storedata.model.entity.Roles;
import com.example.storedata.repo.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/test")
@RequiredArgsConstructor
public class TestController {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/create-admin")
    public String createTestAdmin() {
        // Check if employee already exists
        if (employeeRepository.findByEmployeeCode("TEST123").isPresent()) {
            return "Employee with code TEST123 already exists!";
        }

        // Create new employee with known password
        Employee employee = Employee.builder()
                .employeeCode("TEST123")
                .password(passwordEncoder.encode("admin123"))  // Plain password: admin123
                .fullName("Test Admin")
                .email("admin@test.com")
                .role(Roles.ADMIN)
                .status("ACTIVE")
                .createdAt(LocalDateTime.now())
                .build();

        employeeRepository.save(employee);

        return "Test admin created successfully! Use employeeCode: TEST123, password: admin123";
    }
}