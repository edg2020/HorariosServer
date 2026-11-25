package com.example.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

enum Nivel {
    DAW,
    ESO,
    Bachillerato
}

@Entity
@Getter
@Setter
@Table(schema = "grupo")
public class Grupo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 2 ESO / 3 ESO / 1 BACHILLER
    @Column(name = "nombre")
    private String nombre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_curso")
    private Curso id_curso;

    @Enumerated(EnumType.STRING)
    @Column(name = "nivel")
    private Nivel nivel;

    @Column(name = "sesion")
    private Sesion sesion;

    @Column(name = "num_alumnos")
    private int num_alumnos;

    public Grupo() {
    }

    public Grupo(Curso id_curso, String nombre, Nivel nivel,
                 Sesion sesion, int num_alumnos) {
        this.id_curso = id_curso;
        this.nombre = nombre;
        this.nivel = nivel;
        this.sesion = sesion;
        this.num_alumnos = num_alumnos;
    }
}