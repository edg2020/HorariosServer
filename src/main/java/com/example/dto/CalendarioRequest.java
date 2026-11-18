package com.example.dto;

import java.time.LocalDate;

public record CalendarioRequest(
        Long idCurso,
        LocalDate fecha,
        Boolean esLectivo
) {
}