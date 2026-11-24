package com.example.Controller;

import com.example.Repository.DiaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Map;

@RestController("calendarioController")
@RequestMapping("/api/calendario")
public class CalendarioController {

    private final DiaRepository diaRepository;

    public CalendarioController(DiaRepository diaRepository) {
        this.diaRepository = diaRepository;
    }

    @PostMapping("/bloquear")
    public ResponseEntity<?> bloquearPorRango(
            @RequestParam String from,
            @RequestParam String to
    ) {
        return cambiarEstadoRango(from, to, false);
    }

    @PostMapping("/desbloquear")
    public ResponseEntity<?> desbloquearPorRango(
            @RequestParam String from,
            @RequestParam String to
    ) {
        return cambiarEstadoRango(from, to, true);
    }

    private ResponseEntity<?> cambiarEstadoRango(String from, String to, boolean nuevoStatus) {
        LocalDate fechaFrom;
        LocalDate fechaTo;

        try {
            fechaFrom = LocalDate.parse(from);
            fechaTo = LocalDate.parse(to);

        } catch (DateTimeParseException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", "Las fechas están mal formateadas"));
        }

        if (fechaFrom.isAfter(fechaTo)) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", "La fecha inicial no puede ser posterior a la fecha final"));
        }

        diaRepository.cambiarStatusRangoByFechas(
                fechaFrom,
                fechaTo,
                nuevoStatus
        );

        return ResponseEntity.ok()
                .body(Map.of("mensaje", nuevoStatus ? "El rango de fechas ha sido desbloqueado correctamente" : "El rango de fechas ha sido bloqueado correctamente"));
    }
}