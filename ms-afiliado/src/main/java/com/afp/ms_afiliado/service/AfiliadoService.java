package com.afp.ms_afiliado.service;

import com.afp.ms_afiliado.dto.AfiliadoDTO;
import com.afp.ms_afiliado.dto.AfiliadoMapper;
import com.afp.ms_afiliado.exception.AfiliadoNotFoundException;
import com.afp.ms_afiliado.model.Afiliado;
import com.afp.ms_afiliado.repository.AfiliadoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

// Contiene la lógica de negocio del microservicio de afiliados
// El Controller nunca accede directo al Repository, siempre pasa por el Service
@Slf4j
@Service
public class AfiliadoService {

    // Inyecta el repository para acceder a la base de datos
    @Autowired
    private AfiliadoRepository afiliadoRepository;

    // Obtiene todos los afiliados y los convierte a DTO usando el Mapper
    public List<AfiliadoDTO> listarAfiliados() {
        log.info("[Afiliado Service] Listando todos los afiliados");
        return afiliadoRepository.findAll()
                .stream()
                .map(AfiliadoMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Busca un afiliado por id, lanza excepción si no existe
    public AfiliadoDTO buscarPorId(Integer id) {
        log.info("[Afiliado Service] Buscando afiliado con id: {}", id);
        Afiliado afiliado = afiliadoRepository.findById(id)
                .orElseThrow(() -> new AfiliadoNotFoundException(
                        "Afiliado no encontrado con id: " + id));
        return AfiliadoMapper.toDTO(afiliado);
    }

    // Guarda un nuevo afiliado en la base de datos
    public AfiliadoDTO guardar(AfiliadoDTO dto) {
        log.info("[Afiliado Service] Guardando nuevo afiliado: {}", dto.getNombre());
        Afiliado afiliado = AfiliadoMapper.toEntity(dto);
        return AfiliadoMapper.toDTO(afiliadoRepository.save(afiliado));
    }

    // Elimina un afiliado por id, lanza excepción si no existe
    public void eliminar(Integer id) {
        log.info("[Afiliado Service] Eliminando afiliado con id: {}", id);
        if (!afiliadoRepository.existsById(id)) {
            throw new AfiliadoNotFoundException(
                    "Afiliado no encontrado con id: " + id);
        }
        afiliadoRepository.deleteById(id);
    }
}