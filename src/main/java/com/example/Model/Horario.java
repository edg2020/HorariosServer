package com.example.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Time;

@Entity
@Table(schema = "horario")
public class Horario {

    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Getter
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "profesor_id", unique = true)
    private Profesor profesor;

    @Setter
    @Getter
    @Column(name = "hora_inicio")
    private Time hora_inicio;

    @Setter
    @Getter
    @Column(name = "hora_fin")
    private Time hora_fin;

    @Setter
    @Getter
    @Column(name = "modulo")
    private String modulo;

}
