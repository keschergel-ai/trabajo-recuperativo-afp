package com.afp.ms_pension.client;

import com.afp.ms_pension.dto.SucursalDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// FeignClient permite llamar a ms-sucursal como si fuera un método Java normal
// name = nombre del servicio, url = dirección donde corre ms-sucursal
@FeignClient(name = "ms-sucursal", url = "http://localhost:8081")
public interface SucursalClient {

    // Llama al endpoint GET /api/v1/sucursales/{id} de ms-sucursal
    // Devuelve los datos de la sucursal como SucursalDTO
    @GetMapping("/api/v1/sucursales/{id}")
    SucursalDTO obtenerSucursalPorId(@PathVariable Integer id);
}