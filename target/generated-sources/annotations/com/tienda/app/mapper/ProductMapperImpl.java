package com.tienda.app.mapper;

import com.tienda.app.dto.ProductDTO;
import com.tienda.app.model.Category;
import com.tienda.app.model.Discount;
import com.tienda.app.model.Product;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-02T16:51:22+0100",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.44.0.v20251118-1623, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public ProductDTO toDTO(Product product) {
        if ( product == null ) {
            return null;
        }

        ProductDTO productDTO = new ProductDTO();

        productDTO.setCategoryId( productCategoryId( product ) );
        productDTO.setDiscountId( productDiscountId( product ) );
        productDTO.setDescription( product.getDescription() );
        productDTO.setId( product.getId() );
        productDTO.setImageUrl( product.getImageUrl() );
        productDTO.setName( product.getName() );
        productDTO.setPrice( product.getPrice() );
        productDTO.setStock( product.getStock() );

        return productDTO;
    }

    @Override
    public Product toEntity(ProductDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Product product = new Product();

        product.setCategory( productDTOToCategory( dto ) );
        product.setDiscount( productDTOToDiscount( dto ) );
        product.setDescription( dto.getDescription() );
        product.setId( dto.getId() );
        product.setImageUrl( dto.getImageUrl() );
        product.setName( dto.getName() );
        product.setPrice( dto.getPrice() );
        product.setStock( dto.getStock() );

        return product;
    }

    private Long productCategoryId(Product product) {
        if ( product == null ) {
            return null;
        }
        Category category = product.getCategory();
        if ( category == null ) {
            return null;
        }
        Long id = category.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long productDiscountId(Product product) {
        if ( product == null ) {
            return null;
        }
        Discount discount = product.getDiscount();
        if ( discount == null ) {
            return null;
        }
        Long id = discount.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected Category productDTOToCategory(ProductDTO productDTO) {
        if ( productDTO == null ) {
            return null;
        }

        Category category = new Category();

        category.setId( productDTO.getCategoryId() );

        return category;
    }

    protected Discount productDTOToDiscount(ProductDTO productDTO) {
        if ( productDTO == null ) {
            return null;
        }

        Discount discount = new Discount();

        discount.setId( productDTO.getDiscountId() );

        return discount;
    }
}
