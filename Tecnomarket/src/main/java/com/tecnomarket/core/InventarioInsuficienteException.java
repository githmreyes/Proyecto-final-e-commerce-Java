package com.tecnomarket.core;

public class InventarioInsuficienteException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public InventarioInsuficienteException(String message) {
        super(message);
    }
}
