package com.example.meteorologia.dto;

import jakarta.validation.constraints.NotNull;

public record AtualizarTemperaturaRequest(
        @NotNull(message = "O campo temperatura e obrigatorio!")
        Double temperatura
) {
}
