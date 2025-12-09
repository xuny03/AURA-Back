package com.tienda.app.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tienda.app.dto.AuthRequestDTO;
import com.tienda.app.dto.AuthResponseDTO;
import com.tienda.app.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4321")
public class AuthController {

    private final AuthService auth;

    @PostMapping("/login")
    public AuthResponseDTO login(@RequestBody AuthRequestDTO dto) {
        return auth.login(dto);
    }

    @PostMapping("/register")
    public AuthResponseDTO register(@RequestBody AuthRequestDTO dto) {
        return auth.register(dto);
    }
}

