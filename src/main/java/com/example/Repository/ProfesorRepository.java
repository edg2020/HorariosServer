package com.example.Repository;

import com.example.Model.Profesor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfesorRepository extends JpaRepository<Profesor, Long> {
    boolean existsByDni(String dni);
    boolean existsByEmail(String email);
    boolean existsByUsuarioId(Long usuarioId);
}
