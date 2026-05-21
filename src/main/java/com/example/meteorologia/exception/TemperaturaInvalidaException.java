package com.example.meteorologia.exception;

public class TemperaturaInvalidaException extends RuntimeException {
    private String message;

    public TemperaturaInvalidaException(String message) {
        super(message);
    }
}
