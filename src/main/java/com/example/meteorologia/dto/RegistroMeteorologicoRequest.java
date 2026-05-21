package com.example.meteorologia.dto;

import jakarta.validation.constraints.*;

public record RegistroMeteorologicoRequest(

        @NotBlank(message = "O campo cidade e obrigatorio!")
        String cidade,

        @NotBlank(message = "O campo pais e obrigatorio!")
        String pais,

        @NotNull(message = "O campo temperatura e obrigatorio!")
        Double temperatura,

        @NotNull(message = "O campo temperaturaMin e obrigatorio!")
        Double temperaturaMin,

        @NotNull(message = "O campo temperaturaMax e obrigatorio!")
        Double temperaturaMax,

        Double sensacaoTermica,

        @NotNull(message = "O campo umidade e obrigatorio!")
        @Min(value = 0, message = "A umidade deve ser entre 0 e 100!")
        @Max(value = 100, message = "A umidade deve ser entre 0 e 100!")
        Integer umidade,

        @NotNull(message = "O campo velocidadeVento e obrigatorio!")
        @DecimalMin(value = "0.0", message = "A velocidade do vento nao pode ser negativa!")
        Double velocidadeVento,

        @Min(value = 0, message = "A direcao do vento deve ser entre 0 e 360 graus!")
        @Max(value = 360, message = "A direcao do vento deve ser entre 0 e 360 graus!")
        Integer direcaoVento,

        @NotBlank(message = "O campo descricao e obrigatorio!")
        String descricao,

        String condicaoClima,

        Integer pressaoAtmosferica,

        Integer visibilidade
) {
}
