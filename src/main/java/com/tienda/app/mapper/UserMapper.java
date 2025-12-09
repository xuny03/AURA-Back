package com.tienda.app.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.tienda.app.dto.UserDTO;
import com.tienda.app.model.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDTO toDTO(User user);

    @Mapping(target = "password", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    User toEntity(UserDTO dto);
}
