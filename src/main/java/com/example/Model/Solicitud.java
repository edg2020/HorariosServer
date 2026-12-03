package com.example.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CurrentTimestamp;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(schema = "solicitud")
public class Solicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_profesor", unique = true)
    private Profesor profesor;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_curso", unique = true)
    private Curso curso;

    @CurrentTimestamp
    @Column(name = "fecha_solicitud", nullable = false)
    private LocalDate fecha_solicitud;

    @ElementCollection
    private List<LocalDate> fechas = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private SolicitudEstado estado = SolicitudEstado.pendiente;

    @Column(name = "motivo")
    private String motivo;

    @Column(name = "plan_actividades")
    private String plan_actividades;

    @Column(name = "observaciones")
    private String observaciones;

    public Solicitud(Profesor profesor, Curso curso, List<LocalDate> fechas, String motivo) {
        this.profesor = profesor;
        this.curso = curso;
        this.fechas = fechas;
        this.motivo = motivo;
    }

    public Solicitud() {
    }
}
