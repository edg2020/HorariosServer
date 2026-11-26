package com.example.Controller.admin;

import com.example.Model.Profesor;
import com.example.Repository.ProfesorRepository;
import com.example.Service.ProfesorService;
import com.example.dto.ProfesorRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController("profesorAdminController")
@RequestMapping("/api/admin/profesores")
public class ProfesorController {

    private ProfesorRepository profesorRepository;
    private final ProfesorService profesorService;

    public ProfesorController(
            ProfesorService profesorService,
            ProfesorRepository profesorRepository
    ) {
        this.profesorService = profesorService;
        this.profesorRepository = profesorRepository;
    }

    @GetMapping("")
    public List<Profesor> getProfesores() { return profesorRepository.findAll(); }

    @PostMapping("/crear")
    public ResponseEntity<?> crearProfesor(@RequestBody ProfesorRequest request) {
        Profesor profesor = profesorService.crearProfesor(request);
        return ResponseEntity.ok(Map.of("mensaje", "Profesor creado correctamente"));
    }

    @PutMapping("/editar")
    public ResponseEntity<?> editarProfesor(@RequestBody Profesor profesor) {
        Profesor _profesor = profesorRepository.findById(profesor.getId())
                .orElse(null);

        if (_profesor == null) {
            return ResponseEntity.notFound().build();
        }

        _profesor.setDni(profesor.getDni());
        _profesor.setNombre(profesor.getNombre());
        _profesor.setApellidos(profesor.getApellidos());
        _profesor.setEmail(profesor.getEmail());
        _profesor.setActivo(profesor.isActivo());
        _profesor.setCentro(profesor.getCentro());

        profesorRepository.save(_profesor);

        return ResponseEntity.ok(
                Map.of("mensaje", "Profesor editado correctamente")
        );
    }

    @PostMapping("/search")
    public ResponseEntity<?> buscarProfesor() {
        return ResponseEntity.ok().build();
    }
}