package com.appointment.example.repository;

import com.appointment.example.entity.Especialista;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EspecialistaRepository extends JpaRepository<Especialista, Long> {

    Especialista findByEspecialistaId(Long especialistaId);
    Especialista findByIsActiveTrue();
    Especialista findByIsActiveFalse();

    
    
}
