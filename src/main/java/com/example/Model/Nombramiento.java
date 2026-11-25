package com.example.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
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

}
