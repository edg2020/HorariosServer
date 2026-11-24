package com.example.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(schema = "solicitud")
public class Solicitud {

    @Setter
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Getter
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_profesor", unique = true)
    private Profesor profesor;

    @Setter
    @Getter
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_curso", unique = true)
    private Curso curso;

    // Cuando se ha realizado la solicitud
    @Setter
    @Getter
    @Column(name = "fecha_solicitud")
    private LocalDate fecha_solicitud;

    @Setter
    @Getter
    @Column(name = "fecha_inicio")
    private LocalDate fecha_inicio;

    @Setter
    @Getter
    @Column(name = "fecha_fin")
    private LocalDate fecha_fin;

    @Setter
    @Getter
    @Column(name = "estado")
    private String estado;

    @Setter
    @Getter
    @Column(name = "motivo")
    private String motivo;

    @Setter
    @Getter
    @Column(name = "plan_actividades")
    private String plan_actividades;

    @Setter
    @Getter
    @Column(name = "observaciones")
    private String observaciones;
}
