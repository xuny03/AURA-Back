package com.tienda.app.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.tienda.app.dto.FavoriteDTO;
import com.tienda.app.model.Favorite;


@Mapper(componentModel = "spring")
public interface FavoriteMapper {
    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "product.id", target = "productId")
    FavoriteDTO toDTO(Favorite favorite);

    @Mapping(target = "user.id", source = "userId")
    @Mapping(target = "product.id", source = "productId")
    Favorite toEntity(FavoriteDTO dto);
}
