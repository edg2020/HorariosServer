package com.example.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(schema = "calendario")
public class Calendario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_curso")
    private Curso id_curso;

    @Column(name = "fecha", unique = true)
    private LocalDate fecha;

    @Column(name = "es_lectivo")
    private boolean es_lectivo;

    @Column(name = "status")
    private boolean status = true;

    public Calendario() {
    }

    public Calendario(Long id_curso,
                      LocalDate fecha_dia, boolean es_lectivo) {

        this.id_curso = new Curso();
        this.id_curso.setId(id_curso);

        this.fecha = fecha_dia;
        this.es_lectivo = es_lectivo;
    }
}
