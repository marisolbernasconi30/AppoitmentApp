package com.appointment.example.repository;

import com.appointment.example.entity.Especialista;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;



public interface EspecialistaRepository extends JpaRepository<Especialista, Long> {

    Especialista findByEspecialistaId(Long especialistaId);
    Especialista findByisActiveEspecialistaTrue();
    Especialista findByisActiveEspecialistaFalse();
    List<Especialista> findAll();
	List<Especialista> findByAreaEspecialista(String areaEspecialista);


    
    
}
