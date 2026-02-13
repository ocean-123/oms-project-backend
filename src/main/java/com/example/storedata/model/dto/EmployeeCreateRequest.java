//package com.example.storedata.model.dto;
//
//import com.example.storedata.model.entity.Roles;
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//import java.time.LocalDate;
//
//@Data
//@Builder
//@NoArgsConstructor
//@AllArgsConstructor
//public class EmployeeCreateRequest {
//    private String employeeCode;
//    private String password;           // plain text — will be encoded in service
//    private String fullName;
//    private String email;
//    private String phone;
//    private String department;
//    private String designation;
//    private LocalDate joinDate;
//    private String address;
//    private Roles role;
//    // NO profileImage field here — it's sent as separate MultipartFile
//}