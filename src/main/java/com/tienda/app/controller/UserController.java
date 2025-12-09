package com.tienda.app.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.tienda.app.dto.UpdateProfileDTO;
import com.tienda.app.dto.UserDTO;
import com.tienda.app.mapper.UserMapper;
import com.tienda.app.model.User;
import com.tienda.app.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;
    private final UserMapper mapper;

    // ======================
    // PERFIL DEL USUARIO
    // ======================
    @GetMapping("/me")
    public UserDTO getMyProfile(Authentication auth) {
        return service.getMyProfile(auth.getName());
    }

    @PutMapping("/me")
    public UserDTO updateMyProfile(
            Authentication auth,
            @RequestBody UpdateProfileDTO dto
    ) {
        return service.updateMyProfile(auth.getName(), dto);
    }

    // ======================
    // CRUD ADMIN / GENERAL
    // ======================
    @GetMapping("/{id}")
    public UserDTO get(@PathVariable Long id) {
        return mapper.toDTO(service.findById(id));
    }

    @PostMapping
    public UserDTO create(@Valid @RequestBody UserDTO dto) {
        User entity = mapper.toEntity(dto);
        entity.setPassword("changeme"); // temporal
        return mapper.toDTO(service.create(entity));
    }
}
