package com.afp.ms_pension.service;

import com.afp.ms_pension.client.AfiliadoClient;
import com.afp.ms_pension.client.SucursalClient;
import com.afp.ms_pension.dto.*;
import com.afp.ms_pension.exception.PensionNotFoundException;
import com.afp.ms_pension.model.Pension;
import com.afp.ms_pension.repository.PensionRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

// Contiene la lógica de negocio del microservicio de pensiones
// Es el único microservicio que usa FeignClient para comunicarse con otros
@Slf4j
@Service
public class PensionService {

    @Autowired
    private PensionRepository pensionRepository;

    // Inyecta los FeignClients para llamar a ms-sucursal y ms-afiliado
    @Autowired
    private SucursalClient sucursalClient;

    @Autowired
    private AfiliadoClient afiliadoClient;

    // Convierte entidad Pension a PensionDTO básico
    private PensionDTO toDTO(Pension pension) {
        PensionDTO dto = new PensionDTO();
        dto.setId(pension.getId());
        dto.setMontoPension(pension.getMontoPension());
        dto.setTipoPension(pension.getTipoPension());
        dto.setFechaInicio(pension.getFechaInicio());
        dto.setAfiliadoId(pension.getAfiliadoId());
        dto.setSucursalId(pension.getSucursalId());
        return dto;
    }

    // Lista todas las pensiones en formato básico
    public List<PensionDTO> listarPensiones() {
        log.info("[Pension Service] Listando todas las pensiones");
        return pensionRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // Busca una pensión por id, lanza excepción si no existe
    public PensionDTO buscarPorId(Integer id) {
        log.info("[Pension Service] Buscando pension con id: {}", id);
        Pension pension = pensionRepository.findById(id)
                .orElseThrow(() -> new PensionNotFoundException(
                        "Pension no encontrada con id: " + id));
        return toDTO(pension);
    }

    // Guarda una nueva pensión en la base de datos
    public PensionDTO guardar(PensionDTO dto) {
        log.info("[Pension Service] Guardando nueva pension");
        Pension pension = new Pension();
        pension.setMontoPension(dto.getMontoPension());
        pension.setTipoPension(dto.getTipoPension());
        pension.setFechaInicio(dto.getFechaInicio());
        pension.setAfiliadoId(dto.getAfiliadoId());
        pension.setSucursalId(dto.getSucursalId());
        return toDTO(pensionRepository.save(pension));
    }

    // Elimina una pensión por id
    public void eliminar(Integer id) {
        log.info("[Pension Service] Eliminando pension con id: {}", id);
        if (!pensionRepository.existsById(id)) {
            throw new PensionNotFoundException(
                    "Pension no encontrada con id: " + id);
        }
        pensionRepository.deleteById(id);
    }

    // Método que integra información de los 3 microservicios
    // Llama a ms-afiliado y ms-sucursal via FeignClient para enriquecer los datos
    // Este es el método más importante del proyecto — demuestra la comunicación entre microservicios
    public PensionDetalleDTO obtenerDetalle(Integer id) {
        log.info("[Pension Service] Obteniendo detalle completo de pension id: {}", id);

        // Obtiene la pensión desde la BD local
        Pension pension = pensionRepository.findById(id)
                .orElseThrow(() -> new PensionNotFoundException(
                        "Pension no encontrada con id: " + id));

        // Llama a ms-afiliado via FeignClient para obtener datos del afiliado
        log.info("[Pension Service] Llamando a ms-afiliado para obtener afiliado id: {}", pension.getAfiliadoId());
        AfiliadoDTO afiliado = afiliadoClient.obtenerAfiliadoPorId(pension.getAfiliadoId());

        // Llama a ms-sucursal via FeignClient para obtener datos de la sucursal
        log.info("[Pension Service] Llamando a ms-sucursal para obtener sucursal id: {}", pension.getSucursalId());
        SucursalDTO sucursal = sucursalClient.obtenerSucursalPorId(pension.getSucursalId());

        // Construye el DTO enriquecido combinando datos de los 3 microservicios
        PensionDetalleDTO detalle = new PensionDetalleDTO();
        detalle.setId(pension.getId());
        detalle.setMontoPension(pension.getMontoPension());
        detalle.setTipoPension(pension.getTipoPension());
        detalle.setFechaInicio(pension.getFechaInicio());
        detalle.setNombreAfiliado(afiliado.getNombre());
        detalle.setPorcentajeCotizacion(afiliado.getPorcentajeCotizacion());
        detalle.setNombreSucursal(sucursal.getNombre());
        detalle.setCantidadEmpleados(sucursal.getCantidadEmpleados());

        return detalle;
    }
}