package com.appointment.example.service;

import java.time.LocalDateTime;
import java.util.List;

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
   boolean existe = turnoRepository.existsTurnoSuperpuesto(
        especialista.getEspecialistaId(),
        inicio,
        fin
);

if (existe) {
    throw new RuntimeException(
        "El especialista ya tiene un turno agendado en ese horario.");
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
     

   public List<Turno> findByFechaInicial(LocalDateTime fechaInicial) {
   return turnoRepository.findByFechaInicial(fechaInicial);
   }

   public Turno findByEspecialistaId(Long especialistaId) {
        return turnoRepository.findById(especialistaId).orElseThrow(() -> new RuntimeException("Especialista no encontrado"));
   }

   public Turno findByUserId(Long userId) { //ACA HAY UN ERROR
    return turnoRepository.findAllById(userId).orElseThrow(() -> new RuntimeException("usuario no encontrado"));
   }

   public Turno update(Long turnoId, Turno turno) {
    
        Turno turnoActualizado = turnoRepository.findById(turnoId).orElseThrow(() -> new RuntimeException("Turno no modificado"));

        turnoActualizado.setEspecialista(turno.getEspecialista());
        turnoActualizado.setUser(turno.getUser());
        turnoActualizado.setFechaFinal(turno.getFechaFinal());
        turnoActualizado.setFechaInicial(turno.getFechaInicial());
        turnoActualizado.setActive(turno.isActive());
        

        return turnoRepository.save(turnoActualizado);
   }


   public List<Turno> listarTurnosInactivos(Long turnoId) {
        return turnoRepository.findByActivaFalse(turnoId);
   }

        
}
