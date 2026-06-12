package com.afp.ms_afiliado.controller;

import com.afp.ms_afiliado.dto.AfiliadoDTO;
import com.afp.ms_afiliado.service.AfiliadoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Expone los endpoints REST del microservicio de afiliados
// El Controller solo recibe peticiones HTTP y delega al Service
@Slf4j
@RestController
@RequestMapping("/api/v1/afiliados")
public class AfiliadoController {

    @Autowired
    private AfiliadoService afiliadoService;

    // GET /api/v1/afiliados - devuelve todos los afiliados con código 200
    @GetMapping
    public ResponseEntity<List<AfiliadoDTO>> listarTodos() {
        log.info("[Afiliado Controller] GET listarTodos");
        return ResponseEntity.ok(afiliadoService.listarAfiliados());
    }

    // GET /api/v1/afiliados/{id} - devuelve un afiliado, 404 si no existe
    @GetMapping("/{id}")
    public ResponseEntity<AfiliadoDTO> obtenerPorId(@PathVariable Integer id) {
        log.info("[Afiliado Controller] GET obtenerPorId: {}", id);
        return ResponseEntity.ok(afiliadoService.buscarPorId(id));
    }

    // POST /api/v1/afiliados - crea un nuevo afiliado, devuelve 201
    @PostMapping
    public ResponseEntity<AfiliadoDTO> crear(@RequestBody AfiliadoDTO dto) {
        log.info("[Afiliado Controller] POST crear");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(afiliadoService.guardar(dto));
    }

    // DELETE /api/v1/afiliados/{id} - elimina un afiliado, devuelve 204
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        log.info("[Afiliado Controller] DELETE eliminar: {}", id);
        afiliadoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}