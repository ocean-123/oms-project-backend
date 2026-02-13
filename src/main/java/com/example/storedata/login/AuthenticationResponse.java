package com.example.storedata.login;


import com.example.storedata.model.entity.Roles;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthenticationResponse {
    private Long id;
    private  String token;
    private String employeeCode;
    private Roles role;
    private LocalDateTime createdAt;



//    private  String message;

}
