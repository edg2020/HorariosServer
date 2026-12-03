package com.example.Controller.admin;

import com.example.Repository.CalendarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController("calendarioAdminController")
@RequestMapping("/api/admin/calendario")
public class CalendarioController {

    private final CalendarioRepository calendarioRepository;

    public CalendarioController(CalendarioRepository calendarioRepository) {
        this.calendarioRepository = calendarioRepository;
    }

    @PostMapping("/bloquear")
    public ResponseEntity<?> bloquearDias(
            @RequestBody List<LocalDate> fechas
    ) {
        calendarioRepository.bloquearDias(fechas);
        return ResponseEntity.ok(Map.of(
                "status", true,
                "mensaje", "Los dias han sido bloqueados correctamente"
        ));
    }

    @PostMapping("/desbloquear")
    public ResponseEntity<?> desbloquearDias(
            @RequestBody List<LocalDate> fechas
    ) {
        calendarioRepository.desbloquearDias(fechas);
        return ResponseEntity.ok(Map.of(
                "status", true,
                "mensaje", "Los dias han sido desbloqueados correctamente"
        ));
    }
}
