package com.julian.backend_finanzas_personales.services.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.julian.backend_finanzas_personales.controllers.dtos.request.UserRegisterRequestDTO;
import com.julian.backend_finanzas_personales.controllers.dtos.responses.UserRegisterResponseDTO;
import com.julian.backend_finanzas_personales.exceptions.UniqueException;
import com.julian.backend_finanzas_personales.persistence.entities.UserEntity;
import com.julian.backend_finanzas_personales.persistence.repositories.UserRepo;
import com.julian.backend_finanzas_personales.services.mappers.UserMapper;

@ExtendWith(MockitoExtension.class)
public class UserServiceImplTest {

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private UserRepo userRepo;

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserServiceImpl userServiceImpl;

    @Test
    void shouldRegisterUserSuccessfully() {

        UserRegisterRequestDTO userRequestDTO = new UserRegisterRequestDTO("julian", "julian@gmail.com", "123456");
        UserRegisterResponseDTO userResponseDTO = new UserRegisterResponseDTO("julian", "julian@gmail.com");

        when(userRepo.existsByUsername("julian")).thenReturn(false);
        when(userRepo.existsByEmail("julian@gmail.com")).thenReturn(false);
        when(passwordEncoder.encode("123456")).thenReturn("passwordHashed");

        UserEntity userEntity = new UserEntity();
        when(userMapper.dtoToEntity(userRequestDTO)).thenReturn(userEntity);

        when(userRepo.save(userEntity)).thenReturn(userEntity);
        when(userMapper.entityToDto(userEntity)).thenReturn(userResponseDTO);

        UserRegisterResponseDTO response = userServiceImpl.register(userRequestDTO);

        assertNotNull(response);
        assertEquals(userResponseDTO, response);
        assertEquals("passwordHashed", userEntity.getPassword());
    }

    @Test
    void shouldThrowExceptionWhenUsernameExists(){
        UserRegisterRequestDTO userRequestDTO = new UserRegisterRequestDTO("julian", "julian@gmail.com", "123456");

        when(userRepo.existsByUsername("julian")).thenReturn(true);

        assertThrows(UniqueException.class, () -> userServiceImpl.register(userRequestDTO));

        verify(userRepo, never()).save(any());
    }

    @Test
    void shouldThrowExceptionWhenEmailExists(){
        UserRegisterRequestDTO userRequestDTO = new UserRegisterRequestDTO("julian", "julian@gmail.com", "123456");

        when(userRepo.existsByEmail("julian@gmail.com")).thenReturn(true);

        assertThrows(UniqueException.class, () -> userServiceImpl.register(userRequestDTO));

        verify(userRepo, never()).save(any());
    }

}