package com.example.storedata.login.service.impl;

import com.example.storedata.config.JwtService;
import com.example.storedata.login.AuthenticationRequest;
import com.example.storedata.login.AuthenticationResponse;
import com.example.storedata.login.service.AuthenticationService;
import com.example.storedata.model.entity.Employee;
import com.example.storedata.repo.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final EmployeeRepository employeeRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Override
    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        try {
            // Authenticate the user
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmployeeCode(),
                            request.getPassword()
                    )
            );
        } catch (AuthenticationException e) {
            throw new RuntimeException("Invalid employee code or password");
        }

        // Load employee details
        Employee employee = employeeRepository.findByEmployeeCode(request.getEmployeeCode())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        // Generate JWT token
        String jwtToken = jwtService.generateToken(employee);

        // Build and return response
        return AuthenticationResponse.builder()
                .id(employee.getId())
                .token(jwtToken)
                .employeeCode(employee.getEmployeeCode())
                .role(employee.getRole())
                .createdAt(employee.getCreatedAt())
                .build();
    }
}