package com.julian.backend_finanzas_personales.persistence.entities;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Table(name = "incomes")
@Entity
@Getter
@Setter
@RequiredArgsConstructor
public class IncomeEntity extends BaseEntity{
    
    @Column(name = "amount", nullable = false)
    private BigDecimal amount;

    @Column(name = "income_description", length = 100)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;
}
