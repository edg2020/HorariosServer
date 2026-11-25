package com.example.Controller.admin;

import com.example.Model.Solicitud;
import com.example.Repository.SolicitudRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController("solicitudAdminController")
@RequestMapping("/api/admin/solicitudes")
public class SolicitudController {

    private SolicitudRepository solicitudRepository;

    public SolicitudController(SolicitudRepository solicitudRepository) {
        this.solicitudRepository = solicitudRepository;
    }

    @GetMapping("")
    public List<Solicitud> getSolicitudes() { return solicitudRepository.findAll(); }

    @PutMapping("/editar")
    public ResponseEntity<?> editarSolicitud(@RequestBody Solicitud solicitud) {
        Solicitud _solicitud = solicitudRepository.findById(solicitud.getId())
                .orElse(null);

        if (_solicitud == null) {
            return ResponseEntity.notFound().build();
        }

        _solicitud.setEstado(solicitud.getEstado());
        _solicitud.setObservaciones(solicitud.getObservaciones());

        solicitudRepository.save(_solicitud);

        return ResponseEntity.ok(
                Map.of("mensaje", "Solicitud editado correctamente")
        );
    }
}