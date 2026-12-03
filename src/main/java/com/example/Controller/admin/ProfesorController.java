package com.example.Controller.admin;

import com.example.Model.Profesor;
import com.example.Repository.ProfesorRepository;
import com.example.Service.ProfesorService;
import com.example.dto.ProfesorRequest;
import org.springframework.http.HttpStatus;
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

    // GET /api/admin/profesores
    @GetMapping("")
    public List<Profesor> getProfesores() { return profesorRepository.findAll(); }

    // POST /api/admin/profesores/crear
    @PostMapping("/crear")
    public ResponseEntity<?> crearProfesor(@RequestBody ProfesorRequest request) {
        Profesor profesor = profesorService.crearProfesor(request);
        return ResponseEntity.ok(Map.of("mensaje", "Profesor creado correctamente"));
    }

    // PUT /api/admin/profesores/editar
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

    // POST /api/admin/profesores/buscar
    @PostMapping("/buscar")
    public ResponseEntity<?> buscarProfesor(@RequestBody String profesorNombre) {
        if (profesorNombre.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of(
                            "status", false,
                            "mensaje", "EL nombre no puede estar vacio"
                    ));
        }

        List<Profesor> profesores = profesorRepository.buscarPorNombreCompleto(profesorNombre);

        if (profesores.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of(
                            "status", false,
                            "mensaje", "No hay profesores con ese nombre"
                    ));
        }

        return ResponseEntity.ok(
                Map.of(
                    "status", true,
                    "profesores", profesores
                )
        );
    }
}