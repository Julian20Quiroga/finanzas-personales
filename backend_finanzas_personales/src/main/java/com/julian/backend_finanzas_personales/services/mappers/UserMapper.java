package com.julian.backend_finanzas_personales.services.mappers;

import org.mapstruct.Mapper;

import com.julian.backend_finanzas_personales.controllers.dtos.request.UserRegisterRequestDTO;
import com.julian.backend_finanzas_personales.controllers.dtos.responses.UserRegisterResponseDTO;
import com.julian.backend_finanzas_personales.persistence.entities.UserEntity;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserEntity dtoToEntity(UserRegisterRequestDTO userDTO);

    UserRegisterResponseDTO entityToDto(UserEntity userEntity);
}
