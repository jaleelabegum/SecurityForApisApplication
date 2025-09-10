package com.example.SecurityForApis.DTO;

import lombok.Data;

@Data
public class AuthRequest {


    private String username;
    private String password;
    private String roles;

}
