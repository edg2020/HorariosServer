package com.example.Repository;

import com.example.Model.Calendario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface CalendarioRepository extends JpaRepository<Calendario, Long> {

    @Transactional
    @Modifying
    @Query("UPDATE Calendario c SET c.status = false WHERE c.fecha IN :fechas")
    void bloquearDias(@Param("fechas") List<LocalDate> fechas);

    @Transactional
    @Modifying
    @Query("UPDATE Calendario c SET c.status = true WHERE c.fecha IN :fechas")
    void desbloquearDias(@Param("fechas") List<LocalDate> fechas);
}