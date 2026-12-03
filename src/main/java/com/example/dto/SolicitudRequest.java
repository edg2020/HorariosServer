package com.example.dto;

import java.time.LocalDate;
import java.util.List;

public record SolicitudRequest(
        Long id_curso,
        List<LocalDate> fechas,
        String motivo
) {}