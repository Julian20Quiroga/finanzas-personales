package com.julian.backend_finanzas_personales.persistence.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.julian.backend_finanzas_personales.persistence.entities.UserEntity;

public interface UserRepo extends JpaRepository<UserEntity, Integer>{
    public Optional<UserEntity> findByUsername(String username);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
