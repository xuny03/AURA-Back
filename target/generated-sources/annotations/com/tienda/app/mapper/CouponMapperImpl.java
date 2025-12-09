package com.tienda.app.mapper;

import com.tienda.app.dto.CouponDTO;
import com.tienda.app.model.Coupon;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-02T16:51:22+0100",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.44.0.v20251118-1623, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class CouponMapperImpl implements CouponMapper {

    @Override
    public CouponDTO toDTO(Coupon coupon) {
        if ( coupon == null ) {
            return null;
        }

        CouponDTO couponDTO = new CouponDTO();

        couponDTO.setCode( coupon.getCode() );
        couponDTO.setId( coupon.getId() );
        couponDTO.setType( coupon.getType() );
        couponDTO.setValue( coupon.getValue() );

        return couponDTO;
    }

    @Override
    public Coupon toEntity(CouponDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Coupon coupon = new Coupon();

        coupon.setCode( dto.getCode() );
        coupon.setId( dto.getId() );
        coupon.setType( dto.getType() );
        coupon.setValue( dto.getValue() );

        return coupon;
    }
}
