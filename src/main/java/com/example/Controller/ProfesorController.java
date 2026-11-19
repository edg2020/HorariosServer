package com.example.Controller;

import com.example.Model.Profesor;
import com.example.Repository.ProfesorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profesores")
public class ProfesorController {

    @Autowired
    private ProfesorRepository profesorRepository;

    @GetMapping("")
    public List<Profesor> getProfesores() {
        return profesorRepository.findAll();
    }
}