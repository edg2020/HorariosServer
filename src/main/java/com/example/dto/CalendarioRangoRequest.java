package com.example.dto;

import java.time.LocalDate;

public record CalendarioRangoRequest(
        Long idCurso,
        LocalDate desde,
        LocalDate hasta
) {
}