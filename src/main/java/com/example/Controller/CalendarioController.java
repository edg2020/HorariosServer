package com.example.Controller;

import com.example.Model.Calendario;
import com.example.Repository.DiaRepository;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    // Bloquear un dia especifico pasando una fecha por el api path
    @PostMapping("/bloquear/{fecha}")
    public ResponseEntity<?> bloquearDia(@PathVariable String fecha) {
        return cambiarEstado(fecha, false);
    }

    // Desbloquear un dia especifico pasando una fecha por el api path
    @PostMapping("/desbloquear/{fecha}")
    public ResponseEntity<?> desbloquearDia(@PathVariable String fecha) {
        return cambiarEstado(fecha, true);
    }

    // Bloquear un rango de dias pasando fechas como parametros
    @PostMapping("/bloquear")
    public ResponseEntity<?> bloquearPorRango(
            @RequestParam String from,
            @RequestParam String to
    ) {
        return cambiarEstadoRango(from, to, false);
    }

    // Desbloquear un rango de dias pasando fechas como parametros
    @PostMapping("/desbloquear")
    public ResponseEntity<?> desbloquearPorRango(
            @RequestParam String from,
            @RequestParam String to
    ) {
        return cambiarEstadoRango(from, to, true);
    }

    private ResponseEntity<?> cambiarEstado(
            String fecha,
            boolean nuevoStatus
    ) {
        LocalDate fechaDate;

        try {
            fechaDate = LocalDate.parse(fecha);
        } catch (DateTimeParseException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", "La fecha está mal formateada"));
        }

        Calendario calendario = diaRepository.findByFecha(fechaDate)
                .orElse(null);

        if (calendario == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("mensaje", "La fecha no existe"));
        }

        if (calendario.isStatus() == nuevoStatus) {
            return ResponseEntity.ok()
                    .body(Map.of("mensaje", "El estado ya tiene el valor solicitado"));
        }

        diaRepository.cambiarStatusDiaByFecha(
                fechaDate,
                nuevoStatus
        );

        return ResponseEntity.ok()
                .body(Map.of("mensaje", nuevoStatus ? "El día ha sido desbloqueado" : "El día ha sido bloqueado"));
    }

    private ResponseEntity<?> cambiarEstadoRango(
            String from,
            String to,
            boolean nuevoStatus
    ) {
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