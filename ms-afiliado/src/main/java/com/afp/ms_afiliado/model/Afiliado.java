package com.afp.ms_afiliado.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

// Esta clase representa la tabla AFILIADOS en la base de datos
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "AFILIADOS")
public class Afiliado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Nombre completo del afiliado (atributo String requerido)
    private String nombre;

    // Porcentaje de cotización del afiliado (atributo numérico requerido)
    private Integer porcentajeCotizacion;

    // Fecha en que se afilió al sistema (atributo fecha requerido)
    private LocalDate fechaAfiliacion;
}