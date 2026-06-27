package com.appointment.example.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.appointment.example.dto.TurnoDTO;
import com.appointment.example.entity.Especialista;
import com.appointment.example.entity.Turno;
import com.appointment.example.repository.EspecialistaRepository;
import com.appointment.example.repository.TurnoRepository;
import com.appointment.example.repository.UserRepository;
import com.appointment.example.entity.User;


@Service
public class TurnoService {

    

    private final TurnoRepository turnoRepository;
    private final EspecialistaRepository especialistaRepository;
    private final UserRepository userRepository;

    public TurnoService(
            TurnoRepository turnoRepository,
            EspecialistaRepository especialistaRepository,
            UserRepository userRepository) {

        this.turnoRepository = turnoRepository;
        this.especialistaRepository = especialistaRepository;
        this.userRepository = userRepository;
    }





    
    //METODO POSTMAPPING CREAR

   public TurnoDTO createTurno(TurnoDTO dto) {

    Especialista especialista = especialistaRepository
            .findById(dto.getEspecialistaId())
            .orElseThrow(() ->
                    new RuntimeException("Especialista no encontrado"));

    User user = userRepository
            .findById(dto.getUserId())
            .orElseThrow(() ->
                    new RuntimeException("Usuario no encontrado"));

    // --- NUEVA LÓGICA: Cálculo automático de los 30 minutos ---
    LocalDateTime inicio = dto.getFechaInicial();
    LocalDateTime fin = inicio.plusMinutes(30);

    // --- NUEVA LÓGICA: Validación de superposición de turnos ---
    // (Buscamos si el especialista ya tiene un turno que se cruce en este rango)
    boolean active = turnoRepository.existsByEspecialistaEspecialistaIdAndFechaInicial(
            especialista.getEspecialistaId(), inicio, fin
    );

    if (active) {
        throw new RuntimeException("El especialista ya tiene un turno agendado en ese horario.");
    }
    // ----------------------------------------------------------

    Turno turno = new Turno();
    turno.setEspecialista(especialista);
    turno.setUser(user);
    turno.setFechaInicial(inicio); // Usamos la fecha de inicio
    turno.setFechaFinal(fin);       // Asignamos el fin calculado automáticamente
    turno.setActive(true);         // Forzamos que nazca activo por defecto

    Turno guardado = turnoRepository.save(turno);

    TurnoDTO respuesta = new TurnoDTO();
    respuesta.setTurnoId(guardado.getTurnoId());
    respuesta.setEspecialistaId(
            guardado.getEspecialista().getEspecialistaId());
    respuesta.setUserId(
            guardado.getUser().getUserId());
    respuesta.setFechaInicial(guardado.getFechaInicial());
    respuesta.setFechaFinal(guardado.getFechaFinal());
    respuesta.setActive(guardado.isActive());

    return respuesta;


}

        
}
