package com.devsenior.cgil;

public class DivisionInvalidaException extends RuntimeException {

    public DivisionInvalidaException(String message) {
        super(message);
    }
}

// Tenemos una sala de cine de 40 sillas y una persona quiere comprar 50.
// int sillasDisponibles
// int boletosAComprar