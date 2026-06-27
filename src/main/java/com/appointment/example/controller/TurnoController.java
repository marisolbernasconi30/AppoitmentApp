package com.appointment.example.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.appointment.example.dto.TurnoDTO;

import com.appointment.example.service.TurnoService;



@RestController
@RequestMapping("/turnos")
public class TurnoController {

    private final TurnoService turnoService;

    public TurnoController(TurnoService turnoService){
        this.turnoService = turnoService;
    }

    //este es un endpoint para CREAR EL TURNO
    @PostMapping("/nuevoTurno") 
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

    //este es un endpoint para listar los turnos segun el especialista

    //este es un endpoint para listar los turnos segun el user

    //este es un endpoint para modificar el turno segun el id del turno

    //este es un endpoint para hacer el eliminado logico (dar de baja un turno) segun el id del turno
    

}
