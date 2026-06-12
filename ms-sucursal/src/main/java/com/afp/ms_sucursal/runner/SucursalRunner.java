package com.afp.ms_sucursal.runner;

import com.afp.ms_sucursal.model.Sucursal;
import com.afp.ms_sucursal.repository.SucursalRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

// CommandLineRunner ejecuta este código automáticamente al iniciar la aplicación
// Se usa para cargar datos iniciales en la base de datos
// La condición count()==0 evita duplicar datos cada vez que reinicia el servidor
@Slf4j
@Component
public class SucursalRunner implements CommandLineRunner {

    @Autowired
    private SucursalRepository sucursalRepository;

    @Override
    public void run(String... args) throws Exception {
        // Solo inserta si la tabla está vacía
        if (sucursalRepository.count() == 0) {
            log.info("[SucursalRunner] Cargando datos iniciales...");

            sucursalRepository.save(new Sucursal(null,
                    "Sucursal Santiago Centro", 45,
                    LocalDate.of(2010, 3, 15)));

            sucursalRepository.save(new Sucursal(null,
                    "Sucursal Providencia", 32,
                    LocalDate.of(2013, 7, 22)));

            sucursalRepository.save(new Sucursal(null,
                    "Sucursal Maipú", 28,
                    LocalDate.of(2017, 11, 5)));

            log.info("[SucursalRunner] 3 sucursales cargadas exitosamente");
        }
    }
}