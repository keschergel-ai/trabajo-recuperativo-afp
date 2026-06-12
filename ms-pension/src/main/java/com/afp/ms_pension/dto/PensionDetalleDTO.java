package com.afp.ms_pension.dto;

import lombok.*;
import java.time.LocalDate;

// DTO enriquecido que integra datos de los 3 microservicios
// Este DTO se llena usando FeignClient para obtener datos de ms-afiliado y ms-sucursal
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PensionDetalleDTO {

    // Datos de la pensión
    private Integer id;
    private Integer montoPension;
    private String tipoPension;
    private LocalDate fechaInicio;

    // Datos del afiliado obtenidos desde ms-afiliado via FeignClient
    private String nombreAfiliado;
    private Integer porcentajeCotizacion;

    // Datos de la sucursal obtenidos desde ms-sucursal via FeignClient
    private String nombreSucursal;
    private Integer cantidadEmpleados;
}