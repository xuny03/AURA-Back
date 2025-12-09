package com.tienda.app.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.tienda.app.model.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {}

