package com.afp.ms_pension.exception;

// Excepción personalizada para cuando no se encuentra una pensión
public class PensionNotFoundException extends RuntimeException {
    public PensionNotFoundException(String mensaje) {
        super(mensaje);
    }
}