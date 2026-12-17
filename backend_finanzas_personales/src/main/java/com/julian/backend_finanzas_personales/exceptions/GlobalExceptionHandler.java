package com.julian.backend_finanzas_personales.exceptions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.julian.backend_finanzas_personales.exceptions.dto.ErrorResponseDTO;
import com.julian.backend_finanzas_personales.exceptions.dto.ValidationErrorResponseDTO;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

        @ExceptionHandler(ResourceNotFoundException.class)
        public ResponseEntity<ErrorResponseDTO> handleResourceNotFoundException(HttpServletRequest request,
                        ResourceNotFoundException exception) {
                ErrorResponseDTO error = new ErrorResponseDTO(
                                HttpStatus.NOT_FOUND.value(),
                                HttpStatus.NOT_FOUND.getReasonPhrase(),
                                exception.getMessage(),
                                request.getRequestURI(),
                                LocalDateTime.now());

                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }

        @ExceptionHandler(UniqueException.class)
        public ResponseEntity<ErrorResponseDTO> handleUniqueException(HttpServletRequest request,
                        UniqueException exception) {
                ErrorResponseDTO error = new ErrorResponseDTO(
                                HttpStatus.CONFLICT.value(),
                                "CONFLICT",
                                exception.getMessage(),
                                request.getRequestURI(),
                                LocalDateTime.now());

                return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
        }

        @ExceptionHandler(BadCredentialsException.class)
        public ResponseEntity<ErrorResponseDTO> handleBadCredentialsException(HttpServletRequest request,
                        BadCredentialsException exception) {
                ErrorResponseDTO error = new ErrorResponseDTO(
                                HttpStatus.UNAUTHORIZED.value(),
                                "BAD_CREDENTIALS",
                                "Correo o contraseña incorrecta. Por favor intente nuevamente",
                                request.getRequestURI(),
                                LocalDateTime.now());

                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
        }

        @ExceptionHandler(NoResourceFoundException.class)
        public ResponseEntity<ErrorResponseDTO> handleBadCredentialsException(HttpServletRequest request,
                        NoResourceFoundException exception) {
                ErrorResponseDTO error = new ErrorResponseDTO(
                                HttpStatus.NOT_FOUND.value(),
                                "RESOURCE_NOT_FOUND",
                                "la ruta o recurso solicitado no existe.",
                                request.getRequestURI(),
                                LocalDateTime.now());

                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }

        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<ValidationErrorResponseDTO> handleValidationException(HttpServletRequest request,
                        MethodArgumentNotValidException exception) {

                Map<String, String> fieldErrors = new HashMap<>();

                exception.getBindingResult().getFieldErrors()
                                .forEach(error -> fieldErrors.putIfAbsent(error.getField(), error.getDefaultMessage()));

                ValidationErrorResponseDTO error = new ValidationErrorResponseDTO(
                                HttpStatus.BAD_REQUEST.value(),
                                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                                "Error de validación",
                                request.getRequestURI(),
                                LocalDateTime.now(),
                                fieldErrors);

                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);

        }

}
