package com.appointment.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.appointment.example.entity.Turno;


public interface TurnoRepository  extends JpaRepository<Turno, Long> {
    
}
