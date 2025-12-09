package com.tienda.app.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tienda.app.dto.UpdateProfileDTO;
import com.tienda.app.dto.UserDTO;
import com.tienda.app.model.User;
import com.tienda.app.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repo;
    private final PasswordEncoder passwordEncoder;

    // ========================
    // CRUD BÁSICO
    // ========================

    public User findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    public User findByEmail(String email) {
        return repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("No existe usuario con email: " + email));
    }

    public List<User> findAll() {
        return repo.findAll();
    }

    public User create(User user) {

        if (repo.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("El email ya está registrado");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return repo.save(user);
    }

    public User update(Long id, User user) {

        User existing = findById(id);

        existing.setUsername(user.getUsername());
        existing.setEmail(user.getEmail());

        return repo.save(existing);
    }

    public void delete(Long id) {

        if (!repo.existsById(id)) {
            throw new RuntimeException("El usuario no existe");
        }

        repo.deleteById(id);
    }

    // ========================
    // PERFIL DEL USUARIO
    // ========================

    public UserDTO getMyProfile(String email) {

        User user = repo.findByEmail(email)
                .orElseThrow();

        return toDTO(user);
    }

    @Transactional
    public UserDTO updateMyProfile(String email, UpdateProfileDTO dto) {

        User user = repo.findByEmail(email)
                .orElseThrow();

        // 🔹 Cambiar username
        if (dto.getUsername() != null && !dto.getUsername().isBlank()) {
            user.setUsername(dto.getUsername());
        }

        // 🔹 Cambiar contraseña
        if (
            dto.getCurrentPassword() != null &&
            dto.getNewPassword() != null &&
            !dto.getNewPassword().isBlank()
        ) {

            if (!passwordEncoder.matches(dto.getCurrentPassword(), user.getPassword())) {
                throw new RuntimeException("Contraseña actual incorrecta");
            }

            user.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        }

        return toDTO(user);
    }

    // ========================
    // MAPPER INTERNO
    // ========================

   private UserDTO toDTO(User user) {

    UserDTO dto = new UserDTO();

    dto.setId(user.getId());
    dto.setEmail(user.getEmail());
    dto.setUsername(user.getUsername());
    dto.setRole(user.getRole());  // ✅ SIN .name()

    return dto;
}

}
