package com.appointment.example.exception;

public class TokenExpiradoException  extends RuntimeException{
        public TokenExpiradoException(String mensaje) {
        super(mensaje);
    }
}
