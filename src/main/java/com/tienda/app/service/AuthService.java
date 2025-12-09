package com.tienda.app.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.tienda.app.dto.AuthRequestDTO;
import com.tienda.app.dto.AuthResponseDTO;
import com.tienda.app.model.User;
import com.tienda.app.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository repo;
    private final JwtService jwtService;
    private final PasswordEncoder encoder;

   public AuthResponseDTO login(AuthRequestDTO dto) {

    User user = repo.findByUsername(dto.getUsername())
        .orElseThrow(() ->
            new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario no encontrado")
        );

    if (!encoder.matches(dto.getPassword(), user.getPassword())) {
        throw new ResponseStatusException(
            HttpStatus.UNAUTHORIZED,
            "Credenciales incorrectas"
        );
    }

    // ✅ PASAMOS EL ROLE REAL DEL USUARIO
    String token = jwtService.generateToken(
            user.getUsername(),
            List.of(user.getRole())
    );

    return new AuthResponseDTO(
            token,
            user.getId(),
            user.getUsername(),
            user.getEmail(),
            user.getRole()
    );
}


    public AuthResponseDTO register(AuthRequestDTO dto) {

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getUsername());
        user.setPassword(encoder.encode(dto.getPassword()));

        repo.save(user);

        String token = jwtService.generateToken(user.getUsername());

        return new AuthResponseDTO(
                token,
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole()
        );
    }
}
