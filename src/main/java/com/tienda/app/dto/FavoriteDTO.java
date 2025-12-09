package com.tienda.app.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class FavoriteDTO {
    private Long id;

    @NotNull
    private Long userId;

    @NotNull
    private Long productId;
}

