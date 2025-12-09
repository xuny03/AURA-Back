package com.tienda.app.dto;

import lombok.Data;

@Data
public class AuthRequestDTO {
    private String username;      // email o username
    private String password;
}
