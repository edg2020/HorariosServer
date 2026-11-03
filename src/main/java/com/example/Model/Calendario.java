package com.example.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;

@Entity
@Table(schema = "calendario")
public class Calendario {

    @Getter
    @Id
    private Timestamp id;

    @Getter
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_curso")
    private Curso id_curso;

    @Getter
    @Setter
    @Column(name = "fecha")
    private LocalDate fecha;

    @Getter
    @Setter
    @Column(name = "es_lectivo")
    private boolean es_lectivo;

    // El dia esta bloqueado? true -> NO BLOQUEADO | false -> BLOQUEADO
    @Getter
    @Setter
    @Column(name = "status")
    private boolean status = true;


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
