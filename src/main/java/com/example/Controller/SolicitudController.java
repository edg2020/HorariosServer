package com.example.Controller;

import com.example.Model.Solicitud;
import com.example.Repository.SolicitudRepository;

import com.example.Security.UserSession;
import com.example.Security.UserSessionContext;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController("solicitudController")
@RequestMapping("/api/solicitud")
public class SolicitudController {
    private final SolicitudRepository solicitudRepository;

    public SolicitudController(SolicitudRepository solicitudRepository) {
        this.solicitudRepository = solicitudRepository;
    }

    @PostMapping("/crear")
    public ResponseEntity<?> crearSolicitud(@RequestBody Solicitud solicitud) {
        UserSession userSession = UserSessionContext.get();

        if (solicitudRepository.existsByProfesor_Usuario_Username(userSession.getUsername())) {
            return ResponseEntity.ok(
                    Map.of(
                            "mensaje", "Ya existe una solicitud creada"
                    )
            );
        }

        solicitudRepository.save(solicitud);

        return ResponseEntity.ok(
                Map.of(
                        "mensaje", "Solicitud creada correctamente"
                )
        );
    }
}