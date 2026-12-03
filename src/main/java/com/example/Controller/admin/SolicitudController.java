package com.example.Controller.admin;

import com.example.Model.Solicitud;
import com.example.Repository.SolicitudRepository;
import com.example.dto.SolicitudDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController("solicitudAdminController")
@RequestMapping("/api/admin/solicitudes")
public class SolicitudController {

    private final SolicitudRepository solicitudRepository;

    public SolicitudController(SolicitudRepository solicitudRepository) {
        this.solicitudRepository = solicitudRepository;
    }

    // /api/admin/solicitudes
    @GetMapping("")
    public List<SolicitudDTO> getSolicitudes() {
        return solicitudRepository.findAll()
                .stream()
                .map(s -> new SolicitudDTO(
                        s.getId(),
                        s.getProfesor().getNombre() + " " + s.getProfesor().getApellidos(),
                        s.getCurso().getId(),
                        s.getFecha_solicitud(),
                        s.getFechas(),
                        s.getEstado(),
                        s.getMotivo()
                ))
                .toList();
    }

    // /api/admin/solicitudes/editar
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

    // /api/admin/solicitudes/aprobar
    @PostMapping("/aprobar")
    public ResponseEntity<?> aprobarSolicitud(@RequestBody Long solicitud_id) {
        Optional<Solicitud> solicitud = solicitudRepository.findById(solicitud_id);

        if (solicitud.isEmpty()) {
            return ResponseEntity.ok(Map.of(
                    "status", false,
                    "mensaje", "La solicitud no existe"
            ));
        }

        return ResponseEntity.ok(Map.of(
                "mensaje", "La solicitud ha sido aprobada"
        ));
    }
}