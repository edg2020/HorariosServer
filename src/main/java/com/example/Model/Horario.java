package com.example.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Time;

enum Sesion {
    MAÑANA,
    TARDE
}

@Entity
@Getter
@Setter
@Table(schema = "horario")
public class Horario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "profesor_id", unique = true)
    private Profesor profesor_id;

    @Column(name = "hora_inicio")
    private Time hora_inicio;

    @Column(name = "hora_fin")
    private Time hora_fin;

    @Column(name = "sesion")
    private Sesion sesion;

    @Column(name = "modulo")
    private String modulo;

}
