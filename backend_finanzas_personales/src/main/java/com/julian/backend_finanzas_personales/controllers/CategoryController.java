package com.julian.backend_finanzas_personales.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.julian.backend_finanzas_personales.controllers.dtos.responses.CategoryResponse;
import com.julian.backend_finanzas_personales.services.CategoryService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;
    
    @GetMapping
    public ResponseEntity<List<CategoryResponse>> getAll() {
        return  ResponseEntity.status(HttpStatus.OK).body(categoryService.getAll());
    }

}
