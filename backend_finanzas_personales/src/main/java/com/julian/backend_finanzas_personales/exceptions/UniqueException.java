package com.julian.backend_finanzas_personales.exceptions;

public class UniqueException extends RuntimeException{

    public UniqueException(String mensaje){
        super(mensaje);
    }

    public UniqueException(String campo, Object value){
        super("El valor '" + value + "' para el campo '" + campo + "' ya existe. Elige otro diferente.");
    }

}
