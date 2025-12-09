package com.tienda.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponseDTO {

    private String token;

    private Long id;
    private String username;
    private String email;
    private String role;
}
