package com.afp.ms_sucursal.service;

import com.afp.ms_sucursal.dto.SucursalDTO;
import com.afp.ms_sucursal.dto.SucursalMapper;
import com.afp.ms_sucursal.exception.SucursalNotFoundException;
import com.afp.ms_sucursal.model.Sucursal;
import com.afp.ms_sucursal.repository.SucursalRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

// Contiene toda la lógica de negocio del microservicio
// El Service es el intermediario entre el Controller y el Repository
// El Controller NUNCA accede directo al Repository, siempre pasa por el Service
@Slf4j
@Service
public class SucursalService {

    // Inyecta el repository para acceder a la base de datos
    @Autowired
    private SucursalRepository sucursalRepository;

    // Obtiene todas las sucursales y las convierte a DTO usando el Mapper
    public List<SucursalDTO> listarSucursales() {
        log.info("[Sucursal Service] Listando todas las sucursales");
        return sucursalRepository.findAll()
                .stream()
                .map(SucursalMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Busca una sucursal por id, lanza excepción si no existe
    public SucursalDTO buscarPorId(Integer id) {
        log.info("[Sucursal Service] Buscando sucursal con id: {}", id);
        Sucursal sucursal = sucursalRepository.findById(id)
                .orElseThrow(() -> new SucursalNotFoundException(
                        "Sucursal no encontrada con id: " + id));
        return SucursalMapper.toDTO(sucursal);
    }

    // Guarda una nueva sucursal en la base de datos
    public SucursalDTO guardar(SucursalDTO dto) {
        log.info("[Sucursal Service] Guardando nueva sucursal: {}", dto.getNombre());
        Sucursal sucursal = SucursalMapper.toEntity(dto);
        return SucursalMapper.toDTO(sucursalRepository.save(sucursal));
    }

    // Elimina una sucursal por id, lanza excepción si no existe
    public void eliminar(Integer id) {
        log.info("[Sucursal Service] Eliminando sucursal con id: {}", id);
        if (!sucursalRepository.existsById(id)) {
            throw new SucursalNotFoundException(
                    "Sucursal no encontrada con id: " + id);
        }
        sucursalRepository.deleteById(id);
    }
}