package com.afp.ms_afiliado.dto;

import lombok.*;
import java.time.LocalDate;

// DTO para transferir datos del afiliado por HTTP
// Separado de la entidad para no exponer datos internos de la BD
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AfiliadoDTO {
    private Integer id;
    private String nombre;
    private Integer porcentajeCotizacion;
    private LocalDate fechaAfiliacion;
}