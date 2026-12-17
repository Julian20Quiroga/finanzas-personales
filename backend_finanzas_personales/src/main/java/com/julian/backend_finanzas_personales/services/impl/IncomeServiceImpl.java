package com.julian.backend_finanzas_personales.services.impl;

import org.springframework.stereotype.Service;

import com.julian.backend_finanzas_personales.controllers.dtos.request.IncomeRequestDTO;
import com.julian.backend_finanzas_personales.controllers.dtos.responses.IncomeResponseDTO;
import com.julian.backend_finanzas_personales.persistence.entities.IncomeEntity;
import com.julian.backend_finanzas_personales.persistence.entities.UserEntity;
import com.julian.backend_finanzas_personales.persistence.repositories.IncomeRepo;
import com.julian.backend_finanzas_personales.services.IncomeService;
import com.julian.backend_finanzas_personales.services.UserService;
import com.julian.backend_finanzas_personales.services.mappers.IncomeMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class IncomeServiceImpl implements IncomeService{

    private final IncomeMapper incomeMapper;
    private final IncomeRepo incomeRepo;
    private final UserService userService;

    @Override
    public IncomeResponseDTO create(IncomeRequestDTO incomeDTO, Integer userId) {
        UserEntity user = userService.getUser(userId);
        IncomeEntity incomeEntity = incomeMapper.dtoToEntity(incomeDTO);

        incomeEntity.setUser(user);

        return incomeMapper.entityToDto(incomeRepo.save(incomeEntity));
    }
    
}
