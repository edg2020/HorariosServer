package com.example.Controller.admin;

import com.example.Model.Calendario;
import com.example.Model.Curso;
import com.example.Repository.CalendarioRepository;
import com.example.Repository.CursoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController("cursoAdminController")
@RequestMapping("/api/admin/cursos")
public class CursoController {

    private CursoRepository cursoRepository;
    private CalendarioRepository calendarioRepository;

    public CursoController(CursoRepository cursoRepository, CalendarioRepository calendarioRepository) {
        this.cursoRepository = cursoRepository;
        this.calendarioRepository = calendarioRepository;
    }

    // GET /api/admin/cursos
    @GetMapping("")
    public List<Curso> getCursos() { return cursoRepository.findAll(); }

    // POST /api/admin/cursos/crear
    @PostMapping("/crear")
    public ResponseEntity<?> crearCurso(@RequestBody Curso curso) {
        String nombre = curso.getNombre() == null ? "" : curso.getNombre().trim();

        if (nombre.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", false,
                    "mensaje", "El nombre del curso es obligatorio"
            ));
        }

        if (curso.getFechaInicio() != null && curso.getFechaFin() != null
                && curso.getFechaFin().isBefore(curso.getFechaInicio())) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", false,
                    "mensaje", "La fecha de fin no puede ser anterior a la de inicio"
            ));
        }

        if (cursoRepository.existsByNombre(nombre)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of(
                    "status", false,
                    "mensaje", "Curso con ese nombre ya existe"
            ));
        }

        curso.setNombre(nombre);
        cursoRepository.save(curso);

        for (LocalDate fecha = curso.getFechaInicio();
             !fecha.isAfter(curso.getFechaFin());
             fecha = fecha.plusDays(1)) {

            Calendario calendario = new Calendario(
                    curso.getId(),
                    fecha,
                    fecha.getDayOfWeek() != DayOfWeek.SATURDAY || fecha.getDayOfWeek() != DayOfWeek.SUNDAY
            );

            calendarioRepository.save(calendario);
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "status", true,
                "mensaje", "Curso creado correctamente"
        ));
    }

    // PUT /api/admin/cursos/editar
    @PutMapping("/editar")
    public ResponseEntity<?> editarCurso(@RequestBody Curso cursoEditar) {
        Curso curso = cursoRepository.findById(cursoEditar.getId())
                .orElse(null);

        if (curso == null) {
            return ResponseEntity.notFound().build();
        }

        curso.setNombre(curso.getNombre());
        curso.setFechaInicio(curso.getFechaInicio());
        curso.setFechaFin(curso.getFechaFin());

        cursoRepository.save(curso);

        return ResponseEntity.ok(
                Map.of("mensaje", "Curso editado correctamente")
        );
    }

    // POST /api/admin/cursos/buscar
    @PostMapping("/buscar")
    public ResponseEntity<?> buscarCurso(@RequestBody String cursoNombre) {
        if (cursoNombre.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of(
                        "status", false,
                        "mensaje", "El nombre no puede estar vacio"
                    ));
        }

        List<Curso> cursos = cursoRepository.findByNombreContainingIgnoreCase(cursoNombre);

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

    // DELETE /api/admin/curso/eliminar
    @DeleteMapping("/eliminar")
    public ResponseEntity<?> eliminarCurso(@RequestBody Long cursoId) {
        Optional<Curso> curso = cursoRepository.findById(cursoId);

        if (curso.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        cursoRepository.delete(curso.get());

        return ResponseEntity.ok(Map.of(
                "status", false,
                "mensaje", "El curso ha sido eliminado"
        ));
    }
}
