package com.tienda.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tienda.app.dto.CouponDTO;
import com.tienda.app.mapper.CouponMapper;
import com.tienda.app.model.Coupon;
import com.tienda.app.service.CouponServiceInterface;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/coupons")
@RequiredArgsConstructor
public class CouponController {

    private final CouponServiceInterface service;
    private final CouponMapper mapper;

    @GetMapping("/{code}")
    public CouponDTO get(@PathVariable String code) {
        // validar con importe 0, solo para comprobar si está activo
        return mapper.toDTO(service.validateCoupon(code, 0.0));
    }

    @PostMapping
    public CouponDTO create(@Valid @RequestBody CouponDTO dto) {
        Coupon saved = service.save(mapper.toEntity(dto));
        return mapper.toDTO(saved);
    }
}

