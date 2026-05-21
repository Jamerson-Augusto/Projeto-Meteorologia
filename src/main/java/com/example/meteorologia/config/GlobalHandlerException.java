package com.example.meteorologia.config;

import com.example.meteorologia.exception.CidadeJaExisteException;
import com.example.meteorologia.exception.DescricaoInvalidaException;
import com.example.meteorologia.exception.ErrorResponse;
import com.example.meteorologia.exception.LocalizacaoInvalidaException;
import com.example.meteorologia.exception.RegistroNaoEncontradoException;
import com.example.meteorologia.exception.TemperaturaInvalidaException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalHandlerException {

    @ExceptionHandler(RegistroNaoEncontradoException.class)
    public ResponseEntity<ErrorResponse> handlerRegistroException(RegistroNaoEncontradoException ex) {
        ErrorResponse errorResponse = new ErrorResponse(
                LocalDateTime.now(),
                ex.getMessage(),
                "Registro meteorologico nao encontrado."
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(CidadeJaExisteException.class)
    public ResponseEntity<ErrorResponse> handlerCidadeException(CidadeJaExisteException ex) {
        ErrorResponse errorResponse = new ErrorResponse(
                LocalDateTime.now(),
                ex.getMessage(),
                "Ja existe um registro para esta cidade."
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(DescricaoInvalidaException.class)
    public ResponseEntity<ErrorResponse> handlerDescricaoException(DescricaoInvalidaException ex) {
        ErrorResponse errorResponse = new ErrorResponse(
                LocalDateTime.now(),
                ex.getMessage(),
                "A descricao ou condicao do clima informada nao e valida para um sistema de meteorologia."
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(TemperaturaInvalidaException.class)
    public ResponseEntity<ErrorResponse> handlerTemperaturaException(TemperaturaInvalidaException ex) {
        ErrorResponse errorResponse = new ErrorResponse(
                LocalDateTime.now(),
                ex.getMessage(),
                "A temperatura minima nao pode ser maior que a temperatura maxima."
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.UNPROCESSABLE_ENTITY);
    }

    @ExceptionHandler(LocalizacaoInvalidaException.class)
    public ResponseEntity<ErrorResponse> handlerLocalizacaoException(LocalizacaoInvalidaException ex) {
        ErrorResponse errorResponse = new ErrorResponse(
                LocalDateTime.now(),
                ex.getMessage(),
                "O pais ou cidade informado nao existe no sistema."
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, String> handleValidationExceptions(
            MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return errors;
    }
}
