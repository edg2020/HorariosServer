package com.example.Controller;

import com.example.Model.Solicitud;
import com.example.Repository.SolicitudRepository;

import com.example.Security.UserSession;
import com.example.Security.UserSessionContext;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController("solicitudController")
@RequestMapping("/api/solicitud")
public class SolicitudController {
    private final SolicitudRepository solicitudRepository;

    public SolicitudController(SolicitudRepository solicitudRepository) {
        this.solicitudRepository = solicitudRepository;
    }

    @GetMapping("")
    public ResponseEntity<?> misSolicitudes() {
        UserSession userSession = UserSessionContext.get();

        Optional<Solicitud> solicitud = solicitudRepository.findByProfesor_Usuario_Username(userSession.getUsername());

        if (solicitud.isEmpty()) {
            return ResponseEntity.ok(Map.of(
                    "status", false,
                    "mensaje", "El profesor no tiene solicitudes"
            ));
        }

        return ResponseEntity.ok(Map.of(
                "status", true,
                "solicitud", solicitud
        ));
    }


    @PostMapping("/crear")
    public ResponseEntity<?> crearSolicitud(@RequestBody Solicitud solicitud) {
        UserSession userSession = UserSessionContext.get();

        if (solicitudRepository.existsByProfesor_Usuario_Username(userSession.getUsername())) {
            return ResponseEntity.ok(
                    Map.of(
                            "status", false,
                            "mensaje", "Ya existe una solicitud creada"
                    )
            );
        }

        solicitudRepository.save(solicitud);

        return ResponseEntity.ok(Map.of(
                "status", true,
                "mensaje", "Solicitud creada correctamente"
                ));
    }
}