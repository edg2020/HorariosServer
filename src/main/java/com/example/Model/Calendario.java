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

    // El dia esta bloqueado? true -> NO BLOQUEADO | false -> BLOQUEADO
    @Column(name = "status")
    private boolean status = true;

    public Long getId() {
        return id;
    }

    public Curso getId_curso() {
        return id_curso;
    }

    public Date getFecha() {
        return fecha;
    }

    public boolean isEs_lectivo() {
        return es_lectivo;
    }

    public boolean isStatus() {
        return status;
    }
}
