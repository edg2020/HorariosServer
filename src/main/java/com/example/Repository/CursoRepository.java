package com.example.Repository;

import com.example.Model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CursoRepository extends JpaRepository<Curso, String> {
    boolean existsByNombre(String nombre);
    Optional<Curso> findById(Long id);
}