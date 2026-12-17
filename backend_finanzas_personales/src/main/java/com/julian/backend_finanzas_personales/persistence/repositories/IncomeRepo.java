package com.julian.backend_finanzas_personales.persistence.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.julian.backend_finanzas_personales.persistence.entities.IncomeEntity;

public interface IncomeRepo extends JpaRepository<IncomeEntity, Integer>{
    
}
