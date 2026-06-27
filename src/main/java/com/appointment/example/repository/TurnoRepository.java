package com.appointment.example.repository;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;

import com.appointment.example.entity.Turno;


public interface TurnoRepository  extends JpaRepository<Turno, Long> {


    boolean existsByEspecialistaEspecialistaIdAndFechaInicial(Long especialistaId, LocalDateTime inicio, LocalDateTime fin);
    
}
