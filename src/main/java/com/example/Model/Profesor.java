package com.example.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Data
@Table(schema = "profesor")
public class Profesor {

    @Setter
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Getter
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", unique = true)
    private Usuario usuario;

    @Setter
    @Getter
    @Column(name = "dni", unique = true)
    private String dni;

    @Setter
    @Getter
    @Column(name = "nombre")
    private String nombre;

    @Setter
    @Getter
    @Column(name = "apellidos")
    private String apellidos;

    @Setter
    @Getter
    @Column(name = "email", unique = true)
    private String email;

    @Setter
    @Getter
    @JsonIgnore
    @Column(name = "activo")
    private boolean activo;

    @Setter
    @Getter
    @Column(name = "centro")
    private String centro;
}