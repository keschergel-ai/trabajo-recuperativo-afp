package com.afp.ms_afiliado.repository;

import com.afp.ms_afiliado.model.Afiliado;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository nos da gratis: save, findAll, findById, deleteById, existsById, count
public interface AfiliadoRepository extends JpaRepository<Afiliado, Integer> {
}