package com.afp.ms_sucursal.dto;

import lombok.*;
import java.time.LocalDate;

// DTO que se usa para enviar y recibir datos de sucursal por HTTP
// Separado de la entidad para no exponer datos internos de la BD
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SucursalDTO {
    private Integer id;
    private String nombre;
    private Integer cantidadEmpleados;
    private LocalDate fechaApertura;
}