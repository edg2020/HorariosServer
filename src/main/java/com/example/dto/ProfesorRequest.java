package com.example.dto;

public record ProfesorRequest(
        String username,
        String password,
        String dni,
        String nombre,
        String apellidos,
        String email,
        String centro
) {}