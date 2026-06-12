package com.afp.ms_afiliado.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Captura todas las excepciones y devuelve respuestas HTTP apropiadas
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Captura AfiliadoNotFoundException y devuelve código 404
    @ExceptionHandler(AfiliadoNotFoundException.class)
    public ResponseEntity<String> handleNotFound(AfiliadoNotFoundException ex) {
        return ResponseEntity.notFound().build();
    }

    // Captura cualquier otro error y devuelve código 500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneral(Exception ex) {
        return ResponseEntity.internalServerError()
                .body("Error interno: " + ex.getMessage());
    }
}