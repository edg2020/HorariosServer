package com.example.Model;

import jakarta.persistence.*;

@Entity
@Table(schema = "curso")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre")
    private String nombre;
}
