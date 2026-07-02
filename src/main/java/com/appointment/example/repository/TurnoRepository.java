package com.appointment.example.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.appointment.example.entity.Especialista;
import com.appointment.example.entity.Turno;


public interface TurnoRepository  extends JpaRepository<Turno, Long> {


    boolean existsByEspecialistaEspecialistaIdAndFechaInicial(Long especialistaId, LocalDateTime inicio, LocalDateTime fin);
    
    @Query("""
    SELECT COUNT(t) > 0
    FROM Turno t
    WHERE t.especialista.especialistaId = :especialistaId
    AND t.active = true
    AND t.fechaInicial < :fin
    AND t.fechaFinal > :inicio
    """)
    boolean existsTurnoSuperpuesto(
        @Param("especialistaId") Long especialistaId,
        @Param("inicio") LocalDateTime inicio,
        @Param("fin") LocalDateTime fin);

    List<Turno> findByActivaFalse(Long turnoId);

    Optional<Especialista> findAllById(Long userId);

    List<Turno> findByFechaInicial(LocalDateTime fechaInicial);

    
        // List<Inscripcion> findByTipoEntrenamientoAndActivaFalse(TipoEntrenamiento tipoEntrenamiento); //ME TRAE LOS INACTIVOS DE CADA ENTRENAMIENTO
}
