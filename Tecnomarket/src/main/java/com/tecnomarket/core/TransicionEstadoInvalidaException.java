package com.tecnomarket.core;

public class TransicionEstadoInvalidaException extends NegocioException {
    private static final long serialVersionUID = 1L;

    public TransicionEstadoInvalidaException(String message) {
        super(message);
    }
}
