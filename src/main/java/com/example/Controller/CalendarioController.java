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
import java.time.LocalDate;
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
        LocalDate fecha_date;

        try {
            fecha_date = LocalDate.parse(fecha);
        } catch (Exception E) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", "La fecha esta mal formateada"));
        }

        Calendario calendario = diaRepository.findByFecha(fecha_date)
                .orElse(null);

        if (calendario == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("mensaje", "La fecha no existe"));
        }

        if (calendario.isStatus() == nuevoStatus) {
            return ResponseEntity.ok()
                    .body(Map.of("mensaje", "El status a actualizar es el mismo al actual"));
        }

        diaRepository.cambiarStatusDiaByFecha(fecha_date, nuevoStatus);

        return ResponseEntity.ok()
                .body(Map.of("mensaje", nuevoStatus ? "El dia ha sido desbloqueado" : "El dia ha sido bloqueado"));
    }
}