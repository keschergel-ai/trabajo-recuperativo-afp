package com.afp.ms_sucursal.dto;

import com.afp.ms_sucursal.model.Sucursal;

// El Mapper convierte entre entidad y DTO manualmente
// Se usa aquí porque ms-sucursal no tiene FeignClient (requisito del enunciado)
public class SucursalMapper {

    // Convierte entidad Sucursal → SucursalDTO para enviar al cliente
    public static SucursalDTO toDTO(Sucursal sucursal) {
        SucursalDTO dto = new SucursalDTO();
        dto.setId(sucursal.getId());
        dto.setNombre(sucursal.getNombre());
        dto.setCantidadEmpleados(sucursal.getCantidadEmpleados());
        dto.setFechaApertura(sucursal.getFechaApertura());
        return dto;
    }

    // Convierte SucursalDTO → entidad Sucursal para guardar en la BD
    public static Sucursal toEntity(SucursalDTO dto) {
        Sucursal sucursal = new Sucursal();
        sucursal.setNombre(dto.getNombre());
        sucursal.setCantidadEmpleados(dto.getCantidadEmpleados());
        sucursal.setFechaApertura(dto.getFechaApertura());
        return sucursal;
    }
}