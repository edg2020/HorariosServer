package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class HorariosApp {
    // Swagger UI: http://localhost:8080/swagger-ui/index.html
    public static void main(String[] args) {
        SpringApplication.run(HorariosApp.class, args);
    }
}