package com.tienda.app.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tienda.app.model.Favorite;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    List<Favorite> findByUserId(Long userId);
}
