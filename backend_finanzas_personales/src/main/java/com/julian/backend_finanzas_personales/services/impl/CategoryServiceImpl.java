package com.julian.backend_finanzas_personales.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.julian.backend_finanzas_personales.controllers.dtos.responses.CategoryResponse;
import com.julian.backend_finanzas_personales.persistence.entities.CategoryEntity;
import com.julian.backend_finanzas_personales.persistence.repositories.CategoryRepo;
import com.julian.backend_finanzas_personales.services.CategoryService;
import com.julian.backend_finanzas_personales.services.mappers.CategoryMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepo categoryRepo;
    private final CategoryMapper categoryMapper;

    @Override
    public List<CategoryResponse> getAll() {
        List<CategoryEntity> entities = categoryRepo.findAll();

        return entities.stream().map(entity -> categoryMapper.entityToDto(entity)).toList();
    }

}
