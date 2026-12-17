package com.julian.backend_finanzas_personales.controllers.dtos.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record IncomeRequestDTO(

    @NotNull
    @Positive
    BigDecimal amount,

    @Size(max = 100)
    String description
) {}