package com.example.Controller.admin;

import com.example.Model.Curso;
import com.example.Repository.CursoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController("cursoAdminController")
@RequestMapping("/api/admin/cursos")
public class CursoController {

    private CursoRepository cursoRepository;

    public CursoController(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    @GetMapping("")
    public List<Curso> getCursos() { return cursoRepository.findAll(); }

    @PostMapping("/crear")
    public ResponseEntity<?> crearCurso(@RequestBody Curso curso) {
        if (cursoRepository.existsByNombre(curso.getNombre())) {
            return ResponseEntity.ok(Map.of("mensaje", "Curso con ese nombre ya existe"));
        }
        cursoRepository.save(curso);
        return ResponseEntity.ok(Map.of("mensaje", "Curso creado correctamente"));
    }

    @PutMapping("/editar")
    public ResponseEntity<?> editarCurso(@RequestBody Curso curso) {
        Curso _curso = cursoRepository.findById(curso.getId())
                .orElse(null);

        if (_curso == null) {
            return ResponseEntity.notFound().build();
        }

        _curso.setNombre(curso.getNombre());
        _curso.setFechaInicio(curso.getFechaInicio());
        _curso.setFechaFin(curso.getFechaFin());

        cursoRepository.save(_curso);

        return ResponseEntity.ok(
                Map.of("mensaje", "Curso editado correctamente")
        );
    }

    @PostMapping("/search")
    public ResponseEntity<?> buscarCurso(@RequestBody String nombre) {
        Optional<List<Curso>> cursos = cursoRepository.findByNombre(nombre);

        if (cursos.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of(
                            "status", false,
                            "mensaje", "No hay cursos con ese nombre"
                    ));
        }

        return ResponseEntity.ok(
                Map.of(
                        "status", true,
                        "cursos", cursos
                )
        );
    }
}
