package com.julian.backend_finanzas_personales.services;

import java.util.List;

import com.julian.backend_finanzas_personales.controllers.dtos.responses.CategoryResponse;

public interface CategoryService {
    List<CategoryResponse> getAll();
}