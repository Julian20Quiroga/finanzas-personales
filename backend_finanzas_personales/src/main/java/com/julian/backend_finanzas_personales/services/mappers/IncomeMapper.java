package com.julian.backend_finanzas_personales.services.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.julian.backend_finanzas_personales.controllers.dtos.request.IncomeRequestDTO;
import com.julian.backend_finanzas_personales.controllers.dtos.responses.IncomeResponseDTO;
import com.julian.backend_finanzas_personales.persistence.entities.IncomeEntity;

@Mapper(componentModel = "spring")
public interface IncomeMapper {
    
    @Mapping(target = "user", ignore = true)
    IncomeEntity dtoToEntity(IncomeRequestDTO incomeDTO);
    
    IncomeResponseDTO entityToDto(IncomeEntity incomeEntity);

}
