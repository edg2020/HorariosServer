package com.example.Model;

import jakarta.persistence.*;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;

@Entity
@Table(schema = "calendario")
public class Calendario {

    @Id
    private Timestamp id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_curso")
    private Curso id_curso;

    @Column(name = "fecha")
    private LocalDate fecha;

    @Column(name = "es_lectivo")
    private boolean es_lectivo;

    // El dia esta bloqueado? true -> NO BLOQUEADO | false -> BLOQUEADO
    @Column(name = "status")
    private boolean status = true;

    public Timestamp getId() {
        return id;
    }

    public Curso getId_curso() {
        return id_curso;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public boolean isEs_lectivo() {
        return es_lectivo;
    }

    public boolean isStatus() {
        return status;
    }

    public Calendario() {
    }

    public Calendario(LocalDate id, Long id_curso,
                      LocalDate fecha_dia, boolean es_lectivo) {

        this.id = Timestamp.valueOf(id.atStartOfDay());

        this.id_curso = new Curso();
        this.id_curso.setId(id_curso);

        this.fecha = fecha_dia;
        this.es_lectivo = es_lectivo;
    }
}
