package com.example.Controller;

import com.example.Model.Profesor;
import com.example.Model.Usuario;
import com.example.Repository.ProfesorRepository;
import com.example.Repository.UsuarioRepository;
import com.example.dto.ProfesorRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/profesores")
public class ProfesorController {

    @Autowired
    private ProfesorRepository profesorRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("")
    public List<Profesor> getProfesores() {
        return profesorRepository.findAll();
    }

    // Insertar un profesor
    @PostMapping("")
    public ResponseEntity<?> crearProfesor(@RequestBody ProfesorRequest req) {
        if (isBlank(req.dni()) || isBlank(req.nombre()) || isBlank(req.apellidos()) || isBlank(req.email())) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", "Faltan datos obligatorios: dni, nombre, apellidos y email"));
        }

        String dni = req.dni().trim();
        String email = req.email().trim();

        if (profesorRepository.existsByDni(dni)) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("mensaje", "Ya existe un profesor con ese DNI"));
        }

        if (profesorRepository.existsByEmail(email)) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("mensaje", "Ya existe un profesor con ese email"));
        }

        Profesor profesor = new Profesor();
        profesor.setDni(dni);
        profesor.setNombre(req.nombre().trim());
        profesor.setApellidos(req.apellidos().trim());
        profesor.setEmail(email);
        profesor.setCentro(req.centro());
        profesor.setActivo(req.activo() == null || req.activo());

        // El usuario es opcional: si viene, tiene que existir y no estar ya asignado a otro profesor
        if (req.usuarioId() != null) {
            Usuario usuario = usuarioRepository.findById(req.usuarioId()).orElse(null);

            if (usuario == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("mensaje", "El usuario no existe"));
            }

            if (profesorRepository.existsByUsuarioId(req.usuarioId())) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(Map.of("mensaje", "Ese usuario ya está asignado a otro profesor"));
            }

            profesor.setUsuario(usuario);
        }

        Profesor guardado = profesorRepository.save(profesor);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensaje", "El profesor ha sido creado correctamente", "id", guardado.getId()));
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}