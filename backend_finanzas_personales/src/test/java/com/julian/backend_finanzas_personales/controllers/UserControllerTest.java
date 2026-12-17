package com.julian.backend_finanzas_personales.controllers;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.julian.backend_finanzas_personales.controllers.dtos.request.UserLoginRequestDTO;
import com.julian.backend_finanzas_personales.controllers.dtos.request.UserRegisterRequestDTO;
import com.julian.backend_finanzas_personales.controllers.dtos.responses.UserLoginResponseDTO;
import com.julian.backend_finanzas_personales.controllers.dtos.responses.UserRegisterResponseDTO;
import com.julian.backend_finanzas_personales.security.JwtAuthenticationFilter;
import com.julian.backend_finanzas_personales.services.UserService;

@WebMvcTest(controllers = UserController.class)
@AutoConfigureMockMvc(addFilters = false)
public class UserControllerTest {

    @MockitoBean
    private UserService userService;

    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @MockitoBean
    private AuthenticationEntryPoint authenticationEntryPoint;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldRegisterUserSuccessfully() throws Exception {
        UserRegisterResponseDTO userResponseDTO = new UserRegisterResponseDTO("julian", "julian@gmail.com");
        UserRegisterRequestDTO userRequestDTO = new UserRegisterRequestDTO("julian", "julian@gmail.com", "123456");

        when(userService.register(userRequestDTO)).thenReturn(userResponseDTO);

        mockMvc.perform(post("/api/user/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"username\":\"julian\",\"email\":\"julian@gmail.com\",\"password\":\"123456\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.username").value("julian"))
                .andExpect(jsonPath("$.email").value("julian@gmail.com"));
    }

    @Test
    void shouldLoginUserSuccessfully() throws Exception {
        UserLoginRequestDTO userRequestDTO = new UserLoginRequestDTO("julian@gmail.com", "123456");
        UserLoginResponseDTO userResponseDTO = new UserLoginResponseDTO("tokenJWT");

        when(userService.login(userRequestDTO)).thenReturn(userResponseDTO);

        mockMvc.perform(post("/api/user/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"email\": \"julian@gmail.com\", \"password\": \"123456\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("tokenJWT"));
    }
}