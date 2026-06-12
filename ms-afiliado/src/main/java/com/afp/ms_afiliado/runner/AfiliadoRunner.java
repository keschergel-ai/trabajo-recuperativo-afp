package com.afp.ms_afiliado.runner;

import com.afp.ms_afiliado.model.Afiliado;
import com.afp.ms_afiliado.repository.AfiliadoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

// CommandLineRunner carga datos iniciales automáticamente al iniciar la aplicación
// count()==0 evita duplicar registros cada vez que se reinicia el servidor
@Slf4j
@Component
public class AfiliadoRunner implements CommandLineRunner {

    @Autowired
    private AfiliadoRepository afiliadoRepository;

    @Override
    public void run(String... args) throws Exception {
        // Solo inserta si la tabla está vacía
        if (afiliadoRepository.count() == 0) {
            log.info("[AfiliadoRunner] Cargando datos iniciales...");

            afiliadoRepository.save(new Afiliado(null,
                    "Ana Martínez", 10,
                    LocalDate.of(2015, 4, 12)));

            afiliadoRepository.save(new Afiliado(null,
                    "Pedro Soto", 12,
                    LocalDate.of(2018, 8, 25)));

            afiliadoRepository.save(new Afiliado(null,
                    "Valentina Reyes", 10,
                    LocalDate.of(2020, 1, 30)));

            log.info("[AfiliadoRunner] 3 afiliados cargados exitosamente");
        }
    }
}