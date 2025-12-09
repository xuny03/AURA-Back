package com.tienda.app.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderDTO {

    private Long id;

    private Long userId;

    private String couponCode;

    @NotNull
    private String paymentMethod;

    @NotNull
    private String shippingMethod;

    @NotNull
    private Double total;

    private String status;

    private LocalDateTime createdAt;

    @NotNull
    private List<OrderItemDTO> items;
}
