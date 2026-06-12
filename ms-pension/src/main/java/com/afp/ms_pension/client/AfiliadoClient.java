package com.afp.ms_pension.client;

import com.afp.ms_pension.dto.AfiliadoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// FeignClient que se comunica con ms-afiliado en el puerto 8082
// Permite obtener datos del afiliado desde ms-pension
@FeignClient(name = "ms-afiliado", url = "http://localhost:8082")
public interface AfiliadoClient {

    // Llama al endpoint GET /api/v1/afiliados/{id} de ms-afiliado
    // Devuelve los datos del afiliado como AfiliadoDTO
    @GetMapping("/api/v1/afiliados/{id}")
    AfiliadoDTO obtenerAfiliadoPorId(@PathVariable Integer id);
}
