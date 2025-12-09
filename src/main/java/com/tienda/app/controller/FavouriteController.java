package com.tienda.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tienda.app.dto.FavoriteDTO;
import com.tienda.app.mapper.FavoriteMapper;
import com.tienda.app.model.Favorite;
import com.tienda.app.service.FavoriteService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/favorites")
@RequiredArgsConstructor
public class FavouriteController {

    private final FavoriteService service;
    private final FavoriteMapper mapper;

    @GetMapping("/user/{userId}")
    public List<FavoriteDTO> getUserFavorites(@PathVariable Long userId) {
        return service.getUserFavorites(userId).stream()
                .map(mapper::toDTO)
                .toList();
    }

    @PostMapping
    public FavoriteDTO add(@Valid @RequestBody FavoriteDTO dto) {
        Favorite saved = service.add(dto.getUserId(), dto.getProductId());
        return mapper.toDTO(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}

