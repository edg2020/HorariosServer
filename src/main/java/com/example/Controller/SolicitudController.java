package com.example.Controller;

import com.example.Model.Curso;
import com.example.Model.Profesor;
import com.example.Model.Solicitud;
import com.example.Repository.CursoRepository;
import com.example.Repository.ProfesorRepository;
import com.example.Repository.SolicitudRepository;

import com.example.Security.UserSession;
import com.example.Security.UserSessionContext;
import com.example.dto.SolicitudRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController("solicitudController")
@RequestMapping("/api/solicitud")
public class SolicitudController {
    private final SolicitudRepository solicitudRepository;
    private final ProfesorRepository profesorRepository;
    private final CursoRepository cursoRepository;

    public SolicitudController(SolicitudRepository solicitudRepository, ProfesorRepository profesorRepository, CursoRepository cursoRepository) {
        this.solicitudRepository = solicitudRepository;
        this.profesorRepository = profesorRepository;
        this.cursoRepository = cursoRepository;
    }

    @GetMapping("")
    public ResponseEntity<?> misSolicitudes() {
        UserSession userSession = UserSessionContext.get();

        Optional<Solicitud> solicitud = solicitudRepository.findByProfesor_Usuario_Username(userSession.getUsername());

        if (solicitud.isEmpty()) {
            return ResponseEntity.ok(Map.of(
                    "mensaje", "El profesor no tiene solicitudes"
            ));
        }

        return ResponseEntity.ok(Map.of(
                "solicitud", solicitud
        ));
    }

    @PostMapping("/crear")
    public ResponseEntity<?> crearSolicitud(@RequestBody SolicitudRequest solicitudRequest) {
        UserSession userSession = UserSessionContext.get();

        if (solicitudRepository.existsByProfesor_Usuario_Username(userSession.getUsername())) {
            return ResponseEntity.ok(
                    Map.of(
                            "mensaje", "Ya existe una solicitud creada"
                    )
            );
        }

        if (solicitudRequest.id_curso() == null) {
            return ResponseEntity.badRequest().build();
        }

        Optional<Curso> curso = cursoRepository.findById(solicitudRequest.id_curso());

        if (curso.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Optional<Profesor> profesor = profesorRepository.findByUsuarioUsername(userSession.getUsername());

        Solicitud solicitud = new Solicitud(
                profesor.get(),
                curso.get(),
                solicitudRequest.fechas(),
                solicitudRequest.motivo()
        );

        solicitudRepository.save(solicitud);

        return ResponseEntity.ok(
                Map.of(
                        "mensaje", "Solicitud creada correctamente"
                )
        );
    }
}