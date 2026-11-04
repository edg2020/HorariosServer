package com.example;

import com.example.Model.Calendario;
import com.example.Model.Curso;
import com.example.Repository.CursoRepository;
import com.example.Repository.DiaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {

    private final DiaRepository diaRepository;
    private final CursoRepository cursoRepository;

    public DataLoader(DiaRepository diaRepository, CursoRepository cursoRepository) {
        this.diaRepository = diaRepository;
        this.cursoRepository = cursoRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // LocalDate final_fecha = LocalDate.of(2026, 6, 15);
        // LocalDate inicio_fecha = LocalDate.of(2025, 9, 14);

        // Curso cu1 = new Curso("2025-2026 IESMZ", inicio_fecha, final_fecha);

        // Curso curso_creado = cursoRepository.save(cu1);
        // Long id_curso = curso_creado.getId();

        // Fecha inicio
        // LocalDate fecha = LocalDate.of(2026, 11, 2);

        // for (int i = 0; i < 5; i++) {
        //     LocalDate dia = fecha.plusDays(i);

        //     Calendario calendario = new Calendario(
        //            id_curso,
        //            dia,
        //            true
        //     );

        //     diaRepository.save(calendario);
        // }
    }
}