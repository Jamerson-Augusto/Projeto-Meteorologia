package com.example.meteorologia.exception;

public class LocalizacaoInvalidaException extends RuntimeException {
    private String message;

    public LocalizacaoInvalidaException(String message) {
        super(message);
    }
}
