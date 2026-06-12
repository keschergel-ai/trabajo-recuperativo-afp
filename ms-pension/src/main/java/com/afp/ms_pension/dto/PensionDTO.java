package com.afp.ms_pension.dto;

import lombok.*;
import java.time.LocalDate;

// DTO básico con los datos de la pensión
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PensionDTO {
    private Integer id;
    private Integer montoPension;
    private String tipoPension;
    private LocalDate fechaInicio;
    private Integer afiliadoId;
    private Integer sucursalId;
}