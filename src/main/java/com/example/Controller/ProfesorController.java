package com.example.Controller;

import com.example.Model.Profesor;
import com.example.Repository.ProfesorRepository;
import com.example.Security.UserSession;
import com.example.Security.UserSessionContext;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController("profesorController")
@RequestMapping("/api/profesor")
public class ProfesorController {

    private ProfesorRepository profesorRepository;

    public ProfesorController(ProfesorRepository profesorRepository) {
        this.profesorRepository = profesorRepository;
    }

    @GetMapping("/profile")
    public ResponseEntity<?> getProfile() {
        UserSession userSession = UserSessionContext.get();

        Optional<Profesor> profesor = profesorRepository.findByUsuarioUsername(userSession.getUsername());

        if (profesor.isEmpty()) {
            return ResponseEntity.ok(Map.of(
                    "status", false,
                    "mensaje", "El profesor no ha sido encontrado"
            ));
        }

        return ResponseEntity.ok(Map.of(
                "status", true,
                "user", profesor
        ));
    }
}