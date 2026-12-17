package com.julian.backend_finanzas_personales.controllers.dtos.responses;

import java.math.BigDecimal;

public record IncomeResponseDTO(
    Integer id,
    BigDecimal amount,
    String description
) {}