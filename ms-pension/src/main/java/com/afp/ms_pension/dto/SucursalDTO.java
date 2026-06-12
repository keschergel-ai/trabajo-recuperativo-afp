package com.afp.ms_pension.dto;

import lombok.*;
import java.time.LocalDate;

// Copia del DTO de ms-sucursal para recibir la respuesta del FeignClient
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SucursalDTO {
    private Integer id;
    private String nombre;
    private Integer cantidadEmpleados;
    private LocalDate fechaApertura;
}