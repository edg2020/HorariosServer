package com.example.Controller;

import com.example.Model.Calendario;
import com.example.Repository.DiaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Map;

@RestController
@RequestMapping("/api/calendario")
public class CalendarioController {

    private final DiaRepository diaRepository;

    public CalendarioController(DiaRepository diaRepository) {
        this.diaRepository = diaRepository;
    }

    @PostMapping("/bloquear/{fecha}")
    public ResponseEntity<?> bloquearDia(@PathVariable String fecha) {
        return cambiarEstado(fecha, false);
    }

    @PostMapping("/desbloquear/{fecha}")
    public ResponseEntity<?> desbloquearDia(@PathVariable String fecha) {
        return cambiarEstado(fecha, true);
    }

    private ResponseEntity<?> cambiarEstado(String fecha, boolean nuevoStatus) {
        Timestamp id;
        try {
            id = Timestamp.valueOf(LocalDate.parse(fecha).atStartOfDay());
        } catch (DateTimeParseException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", "Formato de fecha invalido, usa yyyy-MM-dd"));
        }

        Calendario calendario = diaRepository.findById(id).orElse(null);

        if (calendario == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("mensaje", "El dia no existe"));
        }

        if (calendario.isStatus() == nuevoStatus) {
            return ResponseEntity.ok()
                    .body(Map.of("mensaje", nuevoStatus ? "El dia ya esta desbloqueado" : "El dia ya esta bloqueado"));
        }

        diaRepository.cambiarStatusDiaById(id, nuevoStatus);

        return ResponseEntity.ok()
                .body(Map.of("mensaje", nuevoStatus ? "El dia ha sido desbloqueado correctamente" : "El dia ha sido bloqueado correctamente"));
    }
}