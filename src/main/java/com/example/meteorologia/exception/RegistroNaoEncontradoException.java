package com.example.meteorologia.exception;

public class RegistroNaoEncontradoException extends RuntimeException {
    private String message;

    public RegistroNaoEncontradoException(String message) {
        super(message);
    }
}
