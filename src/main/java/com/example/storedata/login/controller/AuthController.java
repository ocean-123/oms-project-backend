package com.example.storedata.login.controller;


import com.example.storedata.login.AuthenticationRequest;
import com.example.storedata.login.AuthenticationResponse;
import com.example.storedata.login.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/check/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationService authenticationService;
    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(@RequestBody AuthenticationRequest request) {
        System.out.println("=== Login Request Received ===");
        System.out.println("Employee Code: " + request.getEmployeeCode());

        AuthenticationResponse response = authenticationService.authenticate(request);

        System.out.println("=== Login Successful ===");
        System.out.println("Token generated for: " + request.getEmployeeCode());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("Auth endpoint is working!");
    }
}