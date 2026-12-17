package com.julian.backend_finanzas_personales.persistence.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Table(name = "categories")
@Entity
@Getter
@Setter
@RequiredArgsConstructor
public class CategoryEntity extends BaseEntity {

    @Column(name = "category_name", nullable = false, unique = true, length = 20)
    private String name;
}
