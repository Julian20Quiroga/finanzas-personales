package com.julian.backend_finanzas_personales.controllers.dtos.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserLoginRequestDTO(

    @NotBlank
    @Email
    String email,

    @NotBlank
    String password
){}
