package com.afp.ms_afiliado.exception;

// Excepción personalizada para cuando no se encuentra un afiliado
// Extiende RuntimeException para que Spring la maneje automáticamente
public class AfiliadoNotFoundException extends RuntimeException {
    public AfiliadoNotFoundException(String mensaje) {
        super(mensaje);
    }
}