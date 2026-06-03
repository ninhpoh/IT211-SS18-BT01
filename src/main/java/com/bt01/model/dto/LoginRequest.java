package com.bt01.model.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}