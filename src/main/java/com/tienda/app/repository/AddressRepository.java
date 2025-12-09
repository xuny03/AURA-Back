package com.tienda.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tienda.app.model.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {}

