package com.julian.backend_finanzas_personales.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.julian.backend_finanzas_personales.controllers.dtos.request.IncomeRequestDTO;
import com.julian.backend_finanzas_personales.controllers.dtos.responses.IncomeResponseDTO;
import com.julian.backend_finanzas_personales.security.CustomUserDetails;
import com.julian.backend_finanzas_personales.services.IncomeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/income")
@RequiredArgsConstructor
public class IncomeController {

    private final IncomeService incomeService;
    
    @PostMapping("/create")
    public ResponseEntity<IncomeResponseDTO> create(@Valid @RequestBody IncomeRequestDTO income, @AuthenticationPrincipal CustomUserDetails userDetails) {
        return ResponseEntity.status(HttpStatus.CREATED).body(incomeService.create(income, userDetails.getId()));
    }

}
