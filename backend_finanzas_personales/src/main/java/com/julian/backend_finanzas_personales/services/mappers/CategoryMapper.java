package com.julian.backend_finanzas_personales.services.mappers;

import org.mapstruct.Mapper;

import com.julian.backend_finanzas_personales.controllers.dtos.responses.CategoryResponse;
import com.julian.backend_finanzas_personales.persistence.entities.CategoryEntity;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryResponse entityToDto(CategoryEntity entity);
}
