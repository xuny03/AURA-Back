package com.tienda.app.service;

import java.time.Instant;

import org.mapstruct.Mapper;
import org.springframework.stereotype.Service;

import com.tienda.app.model.Coupon;
import com.tienda.app.repository.CouponRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class CouponServiceInterface {
	private final CouponRepository repo;

	public Coupon validateCoupon(String code, Double orderAmount) {
		Coupon c = repo.findByCode(code).orElseThrow(() -> new RuntimeException("Cupón no existe"));

		Instant now = Instant.now();
		if (!c.getActive())
			throw new RuntimeException("Cupón inactivo");
		if (c.getStartDate() != null && now.isBefore(c.getStartDate()))
			throw new RuntimeException("Cupón aún no válido");
		if (c.getEndDate() != null && now.isAfter(c.getEndDate()))
			throw new RuntimeException("Cupón expirado");
		if (c.getMinOrder() != null && orderAmount < c.getMinOrder())
			throw new RuntimeException("No alcanzas el mínimo");
		if (c.getMaxUses() != null && c.getUsedCount() >= c.getMaxUses())
			throw new RuntimeException("Cupón sin usos");

		return c;
	}

	public void markAsUsed(Coupon coupon) {
		coupon.setUsedCount(coupon.getUsedCount() + 1);
		repo.save(coupon);
	}

	public Coupon save(Coupon c) {
		return repo.save(c);
	}
}
