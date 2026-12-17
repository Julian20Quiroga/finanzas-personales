package com.julian.backend_finanzas_personales.persistence.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.julian.backend_finanzas_personales.persistence.entities.CategoryEntity;

public interface CategoryRepo extends JpaRepository<CategoryEntity, Integer>{
    
}
