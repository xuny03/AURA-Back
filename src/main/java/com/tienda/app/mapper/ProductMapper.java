package com.tienda.app.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.tienda.app.dto.ProductDTO;
import com.tienda.app.model.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(source = "category.id", target = "categoryId")
    @Mapping(source = "discount.id", target = "discountId")
    ProductDTO toDTO(Product product);

    @Mapping(target = "category.id", source = "categoryId")
    @Mapping(target = "discount.id", source = "discountId")
    Product toEntity(ProductDTO dto);

}
