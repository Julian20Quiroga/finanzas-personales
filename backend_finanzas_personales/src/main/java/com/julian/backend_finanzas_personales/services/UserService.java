package com.julian.backend_finanzas_personales.services;

import com.julian.backend_finanzas_personales.controllers.dtos.request.UserRegisterRequestDTO;
import com.julian.backend_finanzas_personales.controllers.dtos.responses.UserRegisterResponseDTO;

public interface UserService {
    UserRegisterResponseDTO register(UserRegisterRequestDTO userDTO);
}
