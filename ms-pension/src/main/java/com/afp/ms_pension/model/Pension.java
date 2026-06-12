package com.afp.ms_pension.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

// Representa la tabla PENSIONES en la base de datos
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "PENSIONES")
public class Pension {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Monto mensual de la pensión (atributo numérico requerido)
    private Integer montoPension;

    // Tipo de pensión: vejez, invalidez, sobrevivencia
    private String tipoPension;

    // Fecha en que comenzó a recibir la pensión
    private LocalDate fechaInicio;

    // ID del afiliado que recibe la pensión (referencia a ms-afiliado)
    private Integer afiliadoId;

    // ID de la sucursal donde se gestiona la pensión (referencia a ms-sucursal)
    private Integer sucursalId;
}