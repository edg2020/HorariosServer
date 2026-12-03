package com.example.Repository;

import com.example.Model.Profesor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProfesorRepository extends JpaRepository<Profesor, Long> {
    Optional<Profesor> findByUsuarioUsername(String username);
    boolean existsByUsuario_Username(String username);

    @Query("""
        SELECT p FROM Profesor p
        WHERE LOWER(CONCAT(p.nombre, ' ', p.apellidos))
        LIKE LOWER(CONCAT('%', :nombre_completo, '%'))
    """)
    List<Profesor> buscarPorNombreCompleto(@Param("nombre_completo") String nombre_completo);
}