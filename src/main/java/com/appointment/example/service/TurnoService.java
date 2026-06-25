package com.appointment.example.service;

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

    Turno turno = new Turno();

    turno.setEspecialista(especialista);
    turno.setUser(user);
    turno.setFechaInicial(dto.getFechaInicial());
    turno.setFechaFinal(dto.getFechaFinal());
    turno.setActive(dto.isActive());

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
