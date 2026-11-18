package com.example.dto;

public record ProfesorRequest(
        Long usuarioId,
        String dni,
        String nombre,
        String apellidos,
        String email,
        Boolean activo,
        String centro
) {
}