package com.example.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "usuario")
public class Usuario {

    @Setter
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Getter
    @Column(name = "username", unique = true)
    private String username;

    @Setter
    @Getter
    @Column(name = "password")
    private String password;

    @Setter
    @Getter
    @Column(name = "status")
    private boolean status = true;

    @Setter
    @Getter
    @Column(name = "rol")
    private String role;

    public Usuario(String username, String password) {
        this.username = username;
        this.password = password;
    }
}