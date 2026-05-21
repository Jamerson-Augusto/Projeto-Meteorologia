package com.example.meteorologia.dto;

import java.time.LocalDateTime;

public record RegistroMeteorologicoResponse(
        Long id,
        String cidade,
        String pais,
        Double temperatura,
        Double temperaturaMin,
        Double temperaturaMax,
        Double sensacaoTermica,
        Integer umidade,
        Double velocidadeVento,
        Integer direcaoVento,
        String descricao,
        String condicaoClima,
        Integer pressaoAtmosferica,
        Integer visibilidade,
        LocalDateTime dataRegistro
) {
}
