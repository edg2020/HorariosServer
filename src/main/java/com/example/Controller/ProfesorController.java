package com.example.Controller;

import com.example.Model.Profesor;
import com.example.Repository.ProfesorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/profesores")
public class ProfesorController {

    @Autowired
    private ProfesorRepository profesorRepository;

    @GetMapping("")
    public List<Profesor> getProfesores() {
        return profesorRepository.findAll();
    }

    @PutMapping("/editar")
    public ResponseEntity<Profesor> editarProfesor(@RequestBody Profesor profesor) {

        Optional<Profesor> profesorExistente = profesorRepository.findById(profesor.getId());

        if (profesorExistente.isPresent()) {

            Profesor profesorActualizado = profesorExistente.get();

            profesorActualizado.setDni(profesor.getDni());
            profesorActualizado.setNombre(profesor.getNombre());
            profesorActualizado.setApellidos(profesor.getApellidos());
            profesorActualizado.setEmail(profesor.getEmail());
            profesorActualizado.setActivo(profesor.isActivo());
            profesorActualizado.setCentro(profesor.getCentro());

            profesorRepository.save(profesorActualizado);

            return ResponseEntity.ok(profesorActualizado);
        }

        return ResponseEntity.notFound().build();
    }
}