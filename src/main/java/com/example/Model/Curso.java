package com.example.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Date;
import java.time.LocalDate;

@Entity
@Table(schema = "curso")
public class Curso {

    @Setter
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Getter
    @Column(name = "nombre")
    private String nombre;

    @Setter
    @Getter
    @Column(name = "fecha_inicio")
    private LocalDate fecha_inicio;

    @Setter
    @Getter
    @Column(name = "fecha_fin")
    private LocalDate fecha_fin;

    public Curso() {
    }

    public Curso(String nombre, LocalDate fecha_inicio, LocalDate fecha_fin) {
        this.nombre = nombre;
        this.fecha_inicio = fecha_inicio;
        this.fecha_fin = fecha_fin;
    }
}