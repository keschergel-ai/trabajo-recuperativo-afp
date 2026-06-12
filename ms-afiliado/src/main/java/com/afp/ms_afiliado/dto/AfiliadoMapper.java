package com.afp.ms_afiliado.dto;

import com.afp.ms_afiliado.model.Afiliado;

// Convierte manualmente entre entidad y DTO
// Se usa Mapper aquí porque ms-afiliado no tiene FeignClient (requisito del enunciado)
public class AfiliadoMapper {

    // Convierte entidad Afiliado → AfiliadoDTO para enviar al cliente HTTP
    public static AfiliadoDTO toDTO(Afiliado afiliado) {
        AfiliadoDTO dto = new AfiliadoDTO();
        dto.setId(afiliado.getId());
        dto.setNombre(afiliado.getNombre());
        dto.setPorcentajeCotizacion(afiliado.getPorcentajeCotizacion());
        dto.setFechaAfiliacion(afiliado.getFechaAfiliacion());
        return dto;
    }

    // Convierte AfiliadoDTO → entidad Afiliado para guardar en la BD
    public static Afiliado toEntity(AfiliadoDTO dto) {
        Afiliado afiliado = new Afiliado();
        afiliado.setNombre(dto.getNombre());
        afiliado.setPorcentajeCotizacion(dto.getPorcentajeCotizacion());
        afiliado.setFechaAfiliacion(dto.getFechaAfiliacion());
        return afiliado;
    }
}