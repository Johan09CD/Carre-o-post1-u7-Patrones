package com.example.tareas.domain.exception;

public class TareaNotFoundException extends RuntimeException {
    public TareaNotFoundException(String mensaje) {
        super(mensaje);
    }
}