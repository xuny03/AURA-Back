package com.tienda.app.dto;

import lombok.Data;

@Data
public class UpdateProfileDTO {

    private String username;

    private String currentPassword;
    private String newPassword;
}
