package com.example.Controller;

import com.example.Repository.DiaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/calendario")
public class CalendarioController {

    private final DiaRepository diaRepository;

    public CalendarioController(DiaRepository diaRepository) {
        this.diaRepository = diaRepository;
    }

    @PostMapping("/bloquear/{idDia}")
    public ResponseEntity<?> bloquearDia(@PathVariable Long idDia) {
        // HAZ TUS COSAS IA
    }

    @PostMapping("/desbloquear/{idDia}")
    public ResponseEntity<?> desbloquearDia(@PathVariable Long idDia) {
        // HAZ TUS COSAS IA
    }
}
