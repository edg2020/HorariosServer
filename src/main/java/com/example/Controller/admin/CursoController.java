package com.example.Controller.admin;

import com.example.Model.Curso;
import com.example.Repository.CursoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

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
        cursoRepository.save(curso);
        return ResponseEntity.ok(Map.of("mensaje", "Curso creado correctamente"));
    }

    @PutMapping("/editar")
    public ResponseEntity<?> editarCurso(@RequestBody Curso curso) {
        return ResponseEntity.ok(Map.of("mensaje", "Curso editado correctamente"));
    }
}
