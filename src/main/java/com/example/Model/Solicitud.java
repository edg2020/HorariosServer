package com.example.Model;

import jakarta.persistence.*;

@Entity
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

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fecha_solicitud")
    private Calendario fecha_solicitud;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fecha_inicio")
    private Calendario fecha_inicio;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fecha_fin")
    private Calendario fecha_fin;

    @Column(name = "estado")
    private String estado;

    @Column(name = "motivo")
    private String motivo;

    @Column(name = "plan_actividades")
    private String plan_actividades;

    @Column(name = "observaciones")
    private String observaciones;

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public Calendario getFecha_solicitud() {
        return fecha_solicitud;
    }

    public void setFecha_solicitud(Calendario fecha_solicitud) {
        this.fecha_solicitud = fecha_solicitud;
    }

    public Calendario getFecha_fin() {
        return fecha_fin;
    }

    public void setFecha_fin(Calendario fecha_fin) {
        this.fecha_fin = fecha_fin;
    }

    public Calendario getFecha_inicio() {
        return fecha_inicio;
    }

    public void setFecha_inicio(Calendario fecha_inicio) {
        this.fecha_inicio = fecha_inicio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getPlan_actividades() {
        return plan_actividades;
    }

    public void setPlan_actividades(String plan_actividades) {
        this.plan_actividades = plan_actividades;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}
