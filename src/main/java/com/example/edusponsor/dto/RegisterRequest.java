package com.example.edusponsor.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String name;
    private String email;
    private String contact;      // For Institution
    private String organization; // For Sponsor
    private String username;
    private String password;
}
