package com.example.meteorologia.exception;

public class DescricaoInvalidaException extends RuntimeException {
    private String message;

    public DescricaoInvalidaException(String message) {
        super(message);
    }
}
