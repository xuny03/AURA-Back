package com.tienda.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tienda.app.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
List<Order> findByUserId_Id(Long userId);
    List<Order> findAll();
}
