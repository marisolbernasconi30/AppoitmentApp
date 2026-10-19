package com.appointment.example.exception;

public class TurnoNoEncontrado extends RuntimeException {
    public TurnoNoEncontrado(Long id) {
        super("Turno no encontrado: " + id);
    }
}

