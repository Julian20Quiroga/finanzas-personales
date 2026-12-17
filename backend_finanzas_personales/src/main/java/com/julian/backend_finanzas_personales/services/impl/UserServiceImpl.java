package com.julian.backend_finanzas_personales.services.impl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.julian.backend_finanzas_personales.controllers.dtos.request.UserLoginRequestDTO;
import com.julian.backend_finanzas_personales.controllers.dtos.request.UserRegisterRequestDTO;
import com.julian.backend_finanzas_personales.controllers.dtos.responses.UserLoginResponseDTO;
import com.julian.backend_finanzas_personales.controllers.dtos.responses.UserRegisterResponseDTO;
import com.julian.backend_finanzas_personales.exceptions.ResourceNotFoundException;
import com.julian.backend_finanzas_personales.exceptions.UniqueException;
import com.julian.backend_finanzas_personales.persistence.entities.UserEntity;
import com.julian.backend_finanzas_personales.persistence.repositories.UserRepo;
import com.julian.backend_finanzas_personales.security.CustomUserDetails;
import com.julian.backend_finanzas_personales.security.JwtService;
import com.julian.backend_finanzas_personales.services.UserService;
import com.julian.backend_finanzas_personales.services.mappers.UserMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final PasswordEncoder passwordEncoder;
    private final UserRepo userRepo;
    private final UserMapper userMapper;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public UserRegisterResponseDTO register(UserRegisterRequestDTO userDTO) {
        validateUsernameUnique(userDTO.username());
        validateEmailUnique(userDTO.email());

        String passwordHashed = passwordEncoder.encode(userDTO.password());
        UserEntity userEntity = userMapper.dtoToEntity(userDTO);
        userEntity.setPassword(passwordHashed);

        return userMapper.entityToDto(userRepo.save(userEntity));
    }

    private void validateUsernameUnique(String username) {
        if (userRepo.existsByUsername(username)) {
            throw new UniqueException("username", username);
        }
    }

    private void validateEmailUnique(String email) {
        if (userRepo.existsByEmail(email)) {
            throw new UniqueException("email", email);
        }
    }

    @Override
    public UserLoginResponseDTO login(UserLoginRequestDTO userDTO) {
        UsernamePasswordAuthenticationToken userTokenAuth = new UsernamePasswordAuthenticationToken(userDTO.email(),
                userDTO.password());
        CustomUserDetails authentication = (CustomUserDetails) authenticationManager.authenticate(userTokenAuth)
                .getPrincipal();
        String token = jwtService.generateToken(authentication);
        
        return new UserLoginResponseDTO(token);
    }

    @Override
    public UserEntity getUser(Integer userID) {
        return userRepo.findById(userID).orElseThrow(() -> new ResourceNotFoundException("El usuario con id '" + userID + "' no existe"));
    }

}
