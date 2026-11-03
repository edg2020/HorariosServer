package com.example.Repository;

import com.example.Model.Calendario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.sql.Timestamp;
import java.util.Optional;

public interface DiaRepository extends JpaRepository<Calendario, Timestamp> {
    Optional<Calendario> findById(Long id);

    @Modifying
    @Transactional
    @Query("UPDATE Calendario c SET c.status = :status WHERE c.id = :id")
    int cambiarStatusDiaById(@Param("id") Timestamp id, @Param("status") boolean status);
}