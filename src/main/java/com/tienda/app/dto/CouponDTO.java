package com.tienda.app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class CouponDTO {
    private Long id;

    @NotBlank
    private String code;

    @NotBlank
    private String type;

    @NotNull @Positive
    private Double value;
}
