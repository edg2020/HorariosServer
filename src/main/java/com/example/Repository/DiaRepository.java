package com.example.Repository;

import com.example.Model.Calendario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.Optional;

public interface DiaRepository extends JpaRepository<Calendario, Timestamp> {

    @Modifying
    @Transactional
    @Query("UPDATE Calendario c SET c.status = :status WHERE c.fecha = :fecha")
    int cambiarStatusDiaByFecha(
            @Param("fecha") LocalDate fecha,
            @Param("status") boolean status
    );

    Optional<Calendario> findByFecha(LocalDate fecha);

    @Modifying
    @Transactional
    @Query("UPDATE Calendario c SET c.status = :status WHERE c.fecha BETWEEN :fecha_from AND :fecha_to")
    int cambiarStatusRangoByFechas(
            @Param("fecha_from") LocalDate fecha_from,
            @Param("fecha_to") LocalDate fecha_to,
            @Param("status") boolean status
    );
}