package com.afp.ms_pension.controller;

import com.afp.ms_pension.dto.PensionDTO;
import com.afp.ms_pension.dto.PensionDetalleDTO;
import com.afp.ms_pension.service.PensionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Expone los endpoints REST del microservicio de pensiones
@Slf4j
@RestController
@RequestMapping("/api/v1/pensiones")
public class PensionController {

    @Autowired
    private PensionService pensionService;

    // GET /api/v1/pensiones - devuelve todas las pensiones con código 200
    @GetMapping
    public ResponseEntity<List<PensionDTO>> listarTodas() {
        log.info("[Pension Controller] GET listarTodas");
        return ResponseEntity.ok(pensionService.listarPensiones());
    }

    // GET /api/v1/pensiones/{id} - devuelve una pensión, 404 si no existe
    @GetMapping("/{id}")
    public ResponseEntity<PensionDTO> obtenerPorId(@PathVariable Integer id) {
        log.info("[Pension Controller] GET obtenerPorId: {}", id);
        return ResponseEntity.ok(pensionService.buscarPorId(id));
    }

    // GET /api/v1/pensiones/{id}/detalle - devuelve datos integrados de los 3 microservicios
    // Este endpoint demuestra la comunicación entre microservicios via FeignClient
    @GetMapping("/{id}/detalle")
    public ResponseEntity<PensionDetalleDTO> obtenerDetalle(@PathVariable Integer id) {
        log.info("[Pension Controller] GET obtenerDetalle: {}", id);
        return ResponseEntity.ok(pensionService.obtenerDetalle(id));
    }

    // POST /api/v1/pensiones - crea una nueva pensión, devuelve 201
    @PostMapping
    public ResponseEntity<PensionDTO> crear(@RequestBody PensionDTO dto) {
        log.info("[Pension Controller] POST crear");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(pensionService.guardar(dto));
    }

    // DELETE /api/v1/pensiones/{id} - elimina una pensión, devuelve 204
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        log.info("[Pension Controller] DELETE eliminar: {}", id);
        pensionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}