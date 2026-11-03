package com.example.Controller;

import com.example.Model.Calendario;
import com.example.Repository.DiaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Date;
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
        Date fecha_date;

        try {
            fecha_date = Date.valueOf(fecha);
        } catch (Exception E) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", "La fecha esta mal formateada"));
        }

        if (!diaRepository.checkFechaExists(fecha_date)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("mensaje", "La fecha no existe"));
        }

        if (nuevoStatus) {
            // Desbloquear
        } else {
            // Bloquear
        }

        return null;
    }
}