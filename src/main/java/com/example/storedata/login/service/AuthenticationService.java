package com.example.storedata.login.service;


import com.example.storedata.login.AuthenticationRequest;
import com.example.storedata.login.AuthenticationResponse;
import com.example.storedata.model.entity.Employee;

public interface AuthenticationService {


    AuthenticationResponse authenticate(AuthenticationRequest request);
}
