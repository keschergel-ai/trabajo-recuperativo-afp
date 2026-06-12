package com.afp.ms_sucursal.repository;

import com.afp.ms_sucursal.model.Sucursal;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository nos da gratis los métodos: save, findAll, findById, deleteById, count
// No necesitamos escribir ningún query porque solo usamos operaciones básicas
public interface SucursalRepository extends JpaRepository<Sucursal, Integer> {
}