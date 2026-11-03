package com.example.Controller;

import com.example.Model.Calendario;
import com.example.Repository.DiaRepository;
import com.example.dto.BloquearDiaRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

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
