package com.afp.ms_pension.dto;

import lombok.*;
import java.time.LocalDate;

// Copia del DTO de ms-afiliado para recibir la respuesta del FeignClient
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AfiliadoDTO {
    private Integer id;
    private String nombre;
    private Integer porcentajeCotizacion;
    private LocalDate fechaAfiliacion;
}