package com.afp.ms_pension.repository;

import com.afp.ms_pension.model.Pension;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository provee los métodos CRUD básicos automáticamente
public interface PensionRepository extends JpaRepository<Pension, Integer> {
}