package com.afp.ms_pension.runner;

import com.afp.ms_pension.model.Pension;
import com.afp.ms_pension.repository.PensionRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

// Carga datos iniciales automáticamente al iniciar la aplicación
// Los afiliadoId y sucursalId deben coincidir con los registros de ms-afiliado y ms-sucursal
@Slf4j
@Component
public class PensionRunner implements CommandLineRunner {

    @Autowired
    private PensionRepository pensionRepository;

    @Override
    public void run(String... args) throws Exception {
        // Solo inserta si la tabla está vacía
        if (pensionRepository.count() == 0) {
            log.info("[PensionRunner] Cargando datos iniciales...");

            // afiliadoId=1 → Ana Martínez, sucursalId=1 → Sucursal Santiago Centro
            pensionRepository.save(new Pension(null,
                    450000, "vejez",
                    LocalDate.of(2020, 5, 1),
                    1, 1));

            // afiliadoId=2 → Pedro Soto, sucursalId=2 → Sucursal Providencia
            pensionRepository.save(new Pension(null,
                    380000, "invalidez",
                    LocalDate.of(2021, 8, 15),
                    2, 2));

            // afiliadoId=3 → Valentina Reyes, sucursalId=3 → Sucursal Maipú
            pensionRepository.save(new Pension(null,
                    290000, "sobrevivencia",
                    LocalDate.of(2022, 3, 20),
                    3, 3));

            log.info("[PensionRunner] 3 pensiones cargadas exitosamente");
        }
    }
}