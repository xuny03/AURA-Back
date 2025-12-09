package com.tienda.app.mapper;

import org.mapstruct.Mapper;

import com.tienda.app.dto.CouponDTO;
import com.tienda.app.model.Coupon;

@Mapper(componentModel = "spring")
public interface CouponMapper {
    CouponDTO toDTO(Coupon coupon);
    Coupon toEntity(CouponDTO dto);
}

