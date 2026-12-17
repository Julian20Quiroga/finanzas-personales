package com.julian.backend_finanzas_personales.services;

import com.julian.backend_finanzas_personales.controllers.dtos.request.IncomeRequestDTO;
import com.julian.backend_finanzas_personales.controllers.dtos.responses.IncomeResponseDTO;

public interface IncomeService {
    IncomeResponseDTO create(IncomeRequestDTO incomeDTO, Integer userId);
}
