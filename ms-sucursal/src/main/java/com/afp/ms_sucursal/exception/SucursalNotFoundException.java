package com.afp.ms_sucursal.exception;

// Excepción personalizada que se lanza cuando no se encuentra una sucursal
// Extiende RuntimeException para que Spring la maneje automáticamente
public class SucursalNotFoundException extends RuntimeException {
    public SucursalNotFoundException(String mensaje) {
        super(mensaje);
    }
}