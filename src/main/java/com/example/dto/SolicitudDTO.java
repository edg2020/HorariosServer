package com.example.dto;

import com.example.Model.SolicitudEstado;

import java.time.LocalDate;
import java.util.List;

public record SolicitudDTO(
        Long id,
        String profesor,
        Long id_curso,
        LocalDate fecha_solicitud,
        List<LocalDate> fechas,
        SolicitudEstado estado,
        String motivo
) {}
