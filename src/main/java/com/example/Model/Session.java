package com.example.Model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Session {

    private Long id;

    private String username;

    private String role;

    public Session(Long id, String username, String role) {
        this.id = id;
        this.username = username;
        this.role = role;
    }

    public Session() {
    }
}
