package com.example.Controller;

import com.example.Repository.SolicitudRepository;

import com.example.Security.UserSession;
import com.example.Security.UserSessionContext;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController("solicitudController")
@RequestMapping("/api/solicitud")
public class SolicitudController {
    private final SolicitudRepository solicitudRepository;

    public SolicitudController(SolicitudRepository solicitudRepository) {
        this.solicitudRepository = solicitudRepository;
    }

    @GetMapping("/elegir")
    public ResponseEntity<?> elegirDias(
    ) {
        UserSession userSession = UserSessionContext.get();

        return ResponseEntity.ok("hi " + userSession.getUsername() + " Rol: " + userSession.getRole());
    }
}