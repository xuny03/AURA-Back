package com.tienda.app.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderItemDTO {

    @NotNull
    private Long productId;

    @NotNull
    private Integer quantity;

    @NotNull
    private Double unitPrice;
}
