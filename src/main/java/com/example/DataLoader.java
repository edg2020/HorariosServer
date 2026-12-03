package com.example;

import com.example.Model.Calendario;
import com.example.Model.Curso;
import com.example.Model.Profesor;
import com.example.Repository.CursoRepository;
import com.example.Repository.DiaRepository;
import com.example.Repository.ProfesorRepository;
import com.example.Service.ProfesorService;
import com.example.dto.ProfesorRequest;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProfesorService profesorService;
    private final ProfesorRepository profesorRepository;

    public DataLoader(ProfesorService profesorService, ProfesorRepository profesorRepository) {
        this.profesorService = profesorService;
        this.profesorRepository = profesorRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        String username = "admin";
        if (!profesorRepository.existsByUsuario_Username(username)) {
            ProfesorRequest req = new ProfesorRequest(
                    username,
                    "$2a$12$L6FlSqpFMLSLrBpL11klTuDO2.a6cypVk3huPyvn0KOv9NK5mvHT.",
                    "123456789B",
                    "Admin Nombre",
                    "Admin Apellidos",
                    "admin@admin.com",
                    "IES MARCOS ZARAGOZA"
            );

            Profesor profesor = profesorService.crearProfesor(req);
        }
    }
}