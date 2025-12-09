package com.tienda.app.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.tienda.app.model.Discount;

public interface DiscountRepository extends JpaRepository<Discount, Long> {}
