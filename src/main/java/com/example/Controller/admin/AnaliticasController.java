package com.example.Controller.admin;

import com.example.Model.Analiticas;
import com.example.Repository.CursoRepository;
import com.example.Repository.NombramientoRepository;
import com.example.Repository.ProfesorRepository;
import com.example.Repository.SolicitudRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("analiticasAdminController")
@RequestMapping("/api/admin/analiticas")
public class AnaliticasController {

    private ProfesorRepository profesorRepository;
    private NombramientoRepository nombramientoRepository;
    private CursoRepository cursoRepository;
    private SolicitudRepository solicitudRepository;

    public AnaliticasController(ProfesorRepository profesorRepository, NombramientoRepository nombramientoRepository, CursoRepository cursoRepository, SolicitudRepository solicitudRepository) {
        this.profesorRepository = profesorRepository;
        this.nombramientoRepository = nombramientoRepository;
        this.cursoRepository = cursoRepository;
        this.solicitudRepository = solicitudRepository;
    }

    @GetMapping("")
    public Analiticas getAnaliticas() {
        Long profesores = profesorRepository.count();
        Long nombramientos = nombramientoRepository.count();
        Long cursos = cursoRepository.count();
        Long solicitudes = solicitudRepository.count();

        return new Analiticas(profesores, nombramientos, cursos, solicitudes);
    }
}
