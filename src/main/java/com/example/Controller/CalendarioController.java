package com.example.Controller;

import com.example.Model.Calendario;
import com.example.Repository.DiaRepository;
import com.example.dto.BloquearDiaRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/calendario")
public class CalendarioController {

    private final DiaRepository diaRepository;

    public CalendarioController(DiaRepository diaRepository) {
        this.diaRepository = diaRepository;
    }

    @PostMapping("/bloquear")
    public ResponseEntity<?> bloquearDia(@RequestBody BloquearDiaRequest diaRequest) {
        String idDia = diaRequest.getIdDia();

        if (idDia == null || idDia.isBlank()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", "Falta el id del dia"));
        }

        Calendario calendario = diaRepository
                .findById(idDia)
                .orElse(null);

        if (calendario == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("mensaje", "El dia no existe"));
        }

        if (!calendario.isStatus()) {
            return ResponseEntity.ok()
                    .body(Map.of("mensaje", "El dia ya esta bloqueado"));
        }

        diaRepository.cambiarStatusDiaById(idDia, false);

        return ResponseEntity.ok()
                .body(Map.of("mensaje", "El dia ha sido bloqueado correctamente"));
    }

    @PostMapping("/desbloquear")
    public ResponseEntity<?> desbloquearDia(@RequestBody BloquearDiaRequest diaRequest) {
        String idDia = diaRequest.getIdDia();

        if (idDia == null || idDia.isBlank()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", "Falta el id del dia"));
        }

        Calendario calendario = diaRepository
                .findById(idDia)
                .orElse(null);

        if (calendario == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("mensaje", "El dia no existe"));
        }

        if (calendario.isStatus()) {
            return ResponseEntity.ok()
                    .body(Map.of("mensaje", "El dia ya esta desbloqueado"));
        }

        diaRepository.cambiarStatusDiaById(idDia, true);

        return ResponseEntity.ok()
                .body(Map.of("mensaje", "El dia ha sido desbloqueado correctamente"));
    }
}
