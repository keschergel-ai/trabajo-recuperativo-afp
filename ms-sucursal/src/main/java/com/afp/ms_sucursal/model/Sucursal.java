package com.afp.ms_sucursal.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

// Esta clase representa la tabla SUCURSALES en la base de datos
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "SUCURSALES")
public class Sucursal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Nombre de la sucursal (atributo String requerido)
    private String nombre;

    // Cantidad de empleados (atributo numérico requerido)
    private Integer cantidadEmpleados;

    // Fecha en que abrió la sucursal (atributo fecha requerido)
    private LocalDate fechaApertura;
}