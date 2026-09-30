package com.appointment.example.repository;

import java.time.LocalDateTime;
import java.util.List;
//import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

//import com.appointment.example.entity.Especialista;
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
    boolean existsTurnoSuperpuesto( //el especialista no puede tener dos turnos en el mismo horario
        @Param("especialistaId") Long especialistaId,
        @Param("inicio") LocalDateTime inicio,
        @Param("fin") LocalDateTime fin);

        //esto es para que el usuario no pueda tener dos turnos en el mismo horario
@Query("""
SELECT COUNT(t) > 0
FROM Turno t
WHERE t.user.userId = :userId
AND t.active = true
AND t.fechaInicial < :fin
AND t.fechaFinal > :inicio
""")
boolean existsTurnoSuperpuestoUsuario(
        @Param("userId") Long userId,
        @Param("inicio") LocalDateTime inicio,
        @Param("fin") LocalDateTime fin);
   

    List<Turno> findByFechaInicial(LocalDateTime fechaInicial);

    List<Turno> findByUserUserId(Long userId);

    List<Turno> findByEspecialistaEspecialistaId(Long especialistaId);

}
