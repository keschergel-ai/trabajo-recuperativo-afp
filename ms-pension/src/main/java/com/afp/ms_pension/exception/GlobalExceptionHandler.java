package com.afp.ms_pension.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Captura todas las excepciones y devuelve respuestas HTTP apropiadas
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Captura PensionNotFoundException y devuelve 404
    @ExceptionHandler(PensionNotFoundException.class)
    public ResponseEntity<String> handleNotFound(PensionNotFoundException ex) {
        return ResponseEntity.notFound().build();
    }

    // Captura errores de FeignClient cuando ms-sucursal o ms-afiliado no responden
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneral(Exception ex) {
        return ResponseEntity.internalServerError()
                .body("Error interno: " + ex.getMessage());
    }
}