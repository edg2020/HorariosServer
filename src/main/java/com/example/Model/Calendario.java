package com.example.Model;

import jakarta.persistence.*;

import java.sql.Date;

@Entity
@Table(schema = "calendario")
public class Calendario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_curso", unique = true)
    private Curso id_curso;

    @Column(name = "fecha")
    private Date fecha;

    @Column(name = "es_lectivo")
    private boolean es_lectivo;

    public boolean isEs_lectivo() {
        return es_lectivo;
    }

    public void setEs_lectivo(boolean es_lectivo) {
        this.es_lectivo = es_lectivo;
    }

    public Curso getId_curso() {
        return id_curso;
    }

    public void setId_curso(Curso id_curso) {
        this.id_curso = id_curso;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
}
