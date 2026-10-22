package com.example.Model;

import jakarta.persistence.*;

@Entity
@Table(schema = "nombramiento")
public class Nombramiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_profesor", unique = true)
    private Profesor id_profesor;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_curso", unique = true)
    private Curso id_curso;

    public Curso getId_curso() {
        return id_curso;
    }

    public void setId_curso(Curso id_curso) {
        this.id_curso = id_curso;
    }

    public Profesor getId_profesor() {
        return id_profesor;
    }

    public void setId_profesor(Profesor id_profesor) {
        this.id_profesor = id_profesor;
    }
}
