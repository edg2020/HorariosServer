package com.example.Model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Analiticas {

    private Long profesores;
    private Long cursos;
    private Long nombramientos;
    private Long solicitudes;

    public Analiticas(Long profesores, Long nombramientos, Long cursos, Long solicitudes) {
        this.profesores = profesores;
        this.nombramientos = nombramientos;
        this.cursos = cursos;
        this.solicitudes = solicitudes;
    }
}
