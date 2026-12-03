package com.example;

import at.favre.lib.crypto.bcrypt.BCrypt;
import com.example.Model.*;
import com.example.Repository.AuthRepository;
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
    private final AuthRepository authRepository;

    public DataLoader(ProfesorService profesorService, ProfesorRepository profesorRepository, AuthRepository authRepository) {
        this.profesorService = profesorService;
        this.profesorRepository = profesorRepository;
        this.authRepository = authRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        String admin = "admin";
        String profesor = "profesor";

        // Crear admin de prueba
        if (!authRepository.existsByUsername(admin)) {
            String passwordHash = "$2a$12$HDDIzsqYPEYqMLN/LjMvBumApUgIOXk8uAtdt6v.SDSArrYpvVJGa";

            Usuario usuario = new Usuario(
                    admin,
                    passwordHash,
                    UserRole.admin
            );

            authRepository.save(usuario);
        }

        // Crear profesor de prueba
        if (!profesorRepository.existsByUsuario_Username(profesor)) {
            ProfesorRequest pr = new ProfesorRequest(
                    profesor,
                    "profesor123",
                    "123456789B",
                    "Profesor Nombre",
                    "Profesor Apellidos",
                    "profesor@profesor.com",
                    "IES MARCOS ZARAGOZA"
            );

            profesorService.crearProfesor(pr);
        }
    }
}