package com.example.meteorologia.exception;

public class CidadeJaExisteException extends RuntimeException {
    private String message;

    public CidadeJaExisteException(String message) {
        super(message);
    }
}
