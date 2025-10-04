package com.tecnomarket.core;

public class PagoFallidoException extends NegocioException {
    private static final long serialVersionUID = 1L;

    public PagoFallidoException(String message) {
        super(message);
    }

    public PagoFallidoException(String message, Throwable cause) {
        super(message, cause);
    }
}
