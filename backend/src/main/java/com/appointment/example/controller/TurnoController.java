package com.appointment.example.controller;

import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.appointment.example.dto.TurnoDTO;
import com.appointment.example.entity.Turno;
import com.appointment.example.service.TurnoService;
import java.util.List;





@RestController
@RequestMapping("/turnos")
public class TurnoController {

    private final TurnoService turnoService;

    public TurnoController(TurnoService turnoService){
        this.turnoService = turnoService;
    }

    //este es un endpoint para CREAR EL TURNO
    @PostMapping("/nuevoTurno")  //funciona
    public TurnoDTO create(@RequestBody TurnoDTO turnoDTO){
        return turnoService.createTurno(turnoDTO);
    }

    /*
    {
    "especialistaId": 1,
    "userId": 3,
    "fechaInicial": "2026-06-25T10:00:00",
    "fechaFinal": "2026-06-25T11:00:00",
    "active": true
    }
    */
    
    //este es un endpoint para LISTAR LOS TURNOS segun la fecha de inicio
    @GetMapping("/fechaInicio/{fechaInicial}") //FUNCIONA
    public List<Turno> lista(@PathVariable LocalDateTime fechaInicial){
        return turnoService.findByFechaInicial(fechaInicial);
    }
    //http://localhost:8080/turnos/fechaInicio/2026-06-25T10:00:00http://localhost:8080/turnos/fechaInicio/2026-06-25T10:00:00

    //este es un endpoint para listar los turnos segun el especialista
   @GetMapping("/usuario/{userId}") //YA FUNCIONA
    public List<Turno> getUserId(@PathVariable Long userId) {
    return turnoService.findByUserId(userId);
    }

    //este es un endpoint para listar los turnos segun el user
    @GetMapping("/especialista/{especialistaId}")  //YA FUNCIONA
    public List<Turno> getEspecialistaId(@PathVariable Long especialistaId) { 
        return turnoService.findByEspecialistaId(especialistaId);
    }

 //metodo para obtener los turnos disponibles de un especialista segun su id
@GetMapping("/disponibles/{especialistaId}")
public List<Turno> getTurnosDisponibles(
        @PathVariable Long especialistaId,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fechaInicial,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fechaFinal) {

    return turnoService.getTurnosDisponibles(especialistaId, fechaInicial, fechaFinal);
}

    //este es un endpoint para modificar el turno segun el id del turno
    @PutMapping("/modificarTurno/{turnoId}")
    public TurnoDTO updateTurno(
        @PathVariable Long turnoId,
        @RequestBody TurnoDTO dto) {

    return turnoService.updateTurno(turnoId, dto);
    }

    //este es un endpoint para hacer el eliminado logico (dar de baja un turno) segun el id del turno

    @PutMapping("/doneTurno/{turnoId}") //ESTE ES EL METODO PARA COMPLETAR LA CITA, O SEA, PASARLA DE TRUE A FALSE
    //FUNCIONA
    public Turno doneCita(@PathVariable Long turnoId){ 
        return turnoService.turnosInactivos(turnoId);
    }

    

 }
    
