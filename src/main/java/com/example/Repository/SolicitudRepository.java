package com.example.Repository;

import com.example.Model.Solicitud;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SolicitudRepository extends JpaRepository<Solicitud, Long> {
    Optional<Solicitud> findById(Long id);
    boolean existsByProfesor_Usuario_Username(String username);
    Optional<Solicitud> findByProfesor_Usuario_Username(String username);
}
