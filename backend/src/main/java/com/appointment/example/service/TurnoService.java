package com.appointment.example.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import java.time.Duration;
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

        boolean usuarioOcupado = turnoRepository.existsTurnoSuperpuestoUsuario(  //este es para que el usuario no tenga dos turnos en el mismo horario
        user.getUserId(),
        inicio,
        fin);

        if (usuarioOcupado) {
         throw new RuntimeException(
            "El usuario ya tiene un turno en ese horario.");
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

   public List<Turno> findByEspecialistaId(Long especialistaId) {
    return turnoRepository.findByEspecialistaEspecialistaId(especialistaId);
}

  public List<Turno> findByUserId(Long userId) {
    return turnoRepository.findByUserUserId(userId);
}

   public TurnoDTO updateTurno(Long turnoId, TurnoDTO dto) {

    Turno turno = turnoRepository.findById(turnoId)
            .orElseThrow(() -> new RuntimeException("Turno no encontrado"));

    Especialista especialista = especialistaRepository
            .findById(dto.getEspecialistaId())
            .orElseThrow(() -> new RuntimeException("Especialista no encontrado"));

    User user = userRepository
            .findById(dto.getUserId())
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

    // Actualizar el turno existente
    turno.setEspecialista(especialista);
    turno.setUser(user);
    turno.setFechaInicial(dto.getFechaInicial());
    turno.setFechaFinal(dto.getFechaInicial().plusMinutes(30));
    turno.setActive(dto.isActive());

    // Guardar los cambios
    Turno guardado = turnoRepository.save(turno);

    // Convertir a DTO
    TurnoDTO respuesta = new TurnoDTO();
    respuesta.setTurnoId(guardado.getTurnoId());
    respuesta.setEspecialistaId(guardado.getEspecialista().getEspecialistaId());
    respuesta.setUserId(guardado.getUser().getUserId());
    respuesta.setFechaInicial(guardado.getFechaInicial());
    respuesta.setFechaFinal(guardado.getFechaFinal());
    respuesta.setActive(guardado.isActive());

    return respuesta;
}
        
  public Turno turnosInactivos(Long id) {//@PutMapping("/{id}/done")FUNCIONA

        Turno turno = turnoRepository.findById(id).orElseThrow(() -> new RuntimeException("Turno no encontrado"));
        turno.setActive(false);
        return turnoRepository.save(turno);
}

  public List<Turno> getTurnosDisponibles(Long especialistaId) {
       
        Especialista especialista = especialistaRepository.findById(especialistaId)
                .orElseThrow(() -> new RuntimeException("Especialista no encontrado"));

        // Obtener todos los turnos del especialista
        List<Turno> turnosEspecialista = turnoRepository.findByEspecialistaEspecialistaId(especialistaId);
        
        if (fechaFinal.isBefore(fechaInicial)) {
            throw new IllegalArgumentException("La fecha de salida no puede ser menor a la de ingreso.");
        }
        

         // 2. Calcular la duración exacta
        Duration duration = Duration.between(fechaInicial, fechaFinal);
        Long totalMinutes = duration.toMinutes();


        // Filtrar los turnos activos
        List<Turno> turnosDisponibles = turnosEspecialista.stream()
                .filter(Turno::isActive)
                .toList();
        
        return turnosDisponibles;


  }



        
}
