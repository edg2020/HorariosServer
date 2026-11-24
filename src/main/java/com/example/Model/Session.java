package com.example.Model;

import lombok.Getter;
import lombok.Setter;

public class Session {

    @Getter
    @Setter
    private Long id;

    @Getter
    @Setter
    private String username;

    @Getter
    @Setter
    private String role;

    public Session(Long id, String username, String role) {
        this.id = id;
        this.username = username;
        this.role = role;
    }

    public Session() {
    }
}
