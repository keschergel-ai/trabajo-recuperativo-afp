package com.afp.ms_sucursal.controller;

import com.afp.ms_sucursal.dto.SucursalDTO;
import com.afp.ms_sucursal.service.SucursalService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Expone los endpoints REST del microservicio de sucursales
// El Controller solo recibe peticiones HTTP y llama al Service
// NUNCA accede directo al Repository, eso es responsabilidad del Service
@Slf4j
@RestController
@RequestMapping("/api/v1/sucursales")
public class SucursalController {

    @Autowired
    private SucursalService sucursalService;

    // GET /api/v1/sucursales - devuelve todas las sucursales con código 200
    @GetMapping
    public ResponseEntity<List<SucursalDTO>> listarTodas() {
        log.info("[Sucursal Controller] GET listarTodas");
        return ResponseEntity.ok(sucursalService.listarSucursales());
    }

    // GET /api/v1/sucursales/{id} - devuelve una sucursal, 404 si no existe
    @GetMapping("/{id}")
    public ResponseEntity<SucursalDTO> obtenerPorId(@PathVariable Integer id) {
        log.info("[Sucursal Controller] GET obtenerPorId: {}", id);
        return ResponseEntity.ok(sucursalService.buscarPorId(id));
    }

    // POST /api/v1/sucursales - crea una nueva sucursal, devuelve 201
    @PostMapping
    public ResponseEntity<SucursalDTO> crear(@RequestBody SucursalDTO dto) {
        log.info("[Sucursal Controller] POST crear");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(sucursalService.guardar(dto));
    }

    // DELETE /api/v1/sucursales/{id} - elimina una sucursal, devuelve 204
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        log.info("[Sucursal Controller] DELETE eliminar: {}", id);
        sucursalService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}