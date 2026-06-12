package com.afp.ms_sucursal.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Captura todas las excepciones del microservicio y devuelve respuestas HTTP apropiadas
// @RestControllerAdvice hace que este handler aplique a todos los controllers
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Cuando se lanza SucursalNotFoundException devuelve código 404
    @ExceptionHandler(SucursalNotFoundException.class)
    public ResponseEntity<String> handleNotFound(SucursalNotFoundException ex) {
        return ResponseEntity.notFound().build();
    }

    // Captura cualquier otro error inesperado y devuelve código 500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneral(Exception ex) {
        return ResponseEntity.internalServerError()
                .body("Error interno: " + ex.getMessage());
    }
}