package com.example.tareas.domain.exception;

public class TituloInvalidoException extends RuntimeException {
    public TituloInvalidoException(String mensaje) {
        super(mensaje);
    }
}