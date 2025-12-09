package com.tienda.app.service;


import java.time.Instant;
import java.util.List;

import org.springframework.stereotype.Service;

import com.tienda.app.model.Favorite;
import com.tienda.app.repository.FavoriteRepository;
import com.tienda.app.repository.ProductRepository;
import com.tienda.app.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service @RequiredArgsConstructor
public class FavoriteService {
    private final FavoriteRepository repo;
    private final UserRepository userRepo;
    private final ProductRepository productRepo;

    public Favorite add(Long userId, Long productId) {
        boolean exists = repo.findByUserId(userId).stream()
                .anyMatch(f -> f.getProduct().getId().equals(productId));
        if (exists) throw new RuntimeException("Ya está en favoritos");

        Favorite f = new Favorite();
        f.setUser(userRepo.findById(userId).orElseThrow());
        f.setProduct(productRepo.findById(productId).orElseThrow());
        f.setCreatedAt(Instant.now());
        return repo.save(f);
    }

    public List<Favorite> getUserFavorites(Long userId) {
        return repo.findByUserId(userId);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}

