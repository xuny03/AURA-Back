package com.tienda.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {

    private Long id;

    private String name;
    private String description;
    private Double price;
    private Integer stock;

    private String imageUrl;   // ✅ AÑADIR

    private Long categoryId;
    private Long discountId;
}
