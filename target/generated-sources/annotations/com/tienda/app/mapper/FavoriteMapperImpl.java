package com.tienda.app.mapper;

import com.tienda.app.dto.FavoriteDTO;
import com.tienda.app.model.Favorite;
import com.tienda.app.model.Product;
import com.tienda.app.model.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-02T16:51:22+0100",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.44.0.v20251118-1623, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class FavoriteMapperImpl implements FavoriteMapper {

    @Override
    public FavoriteDTO toDTO(Favorite favorite) {
        if ( favorite == null ) {
            return null;
        }

        FavoriteDTO favoriteDTO = new FavoriteDTO();

        favoriteDTO.setUserId( favoriteUserId( favorite ) );
        favoriteDTO.setProductId( favoriteProductId( favorite ) );
        favoriteDTO.setId( favorite.getId() );

        return favoriteDTO;
    }

    @Override
    public Favorite toEntity(FavoriteDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Favorite favorite = new Favorite();

        favorite.setUser( favoriteDTOToUser( dto ) );
        favorite.setProduct( favoriteDTOToProduct( dto ) );
        favorite.setId( dto.getId() );

        return favorite;
    }

    private Long favoriteUserId(Favorite favorite) {
        if ( favorite == null ) {
            return null;
        }
        User user = favorite.getUser();
        if ( user == null ) {
            return null;
        }
        Long id = user.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long favoriteProductId(Favorite favorite) {
        if ( favorite == null ) {
            return null;
        }
        Product product = favorite.getProduct();
        if ( product == null ) {
            return null;
        }
        Long id = product.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected User favoriteDTOToUser(FavoriteDTO favoriteDTO) {
        if ( favoriteDTO == null ) {
            return null;
        }

        User user = new User();

        user.setId( favoriteDTO.getUserId() );

        return user;
    }

    protected Product favoriteDTOToProduct(FavoriteDTO favoriteDTO) {
        if ( favoriteDTO == null ) {
            return null;
        }

        Product product = new Product();

        product.setId( favoriteDTO.getProductId() );

        return product;
    }
}
