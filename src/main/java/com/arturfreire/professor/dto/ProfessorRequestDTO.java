package com.arturfreire.professor.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

import static com.arturfreire.professor.util.Constantes.*;

public record ProfessorRequestDTO(
        @NotBlank(message = E_OBRIGATORIO) String nome,
        @NotBlank(message = E_OBRIGATORIO) String cpf,
        @NotNull(message = E_OBRIGATORIO)
        @Positive(message = MAIOR_QUE_ZERO)
        BigDecimal salario,
        @NotNull(message = E_OBRIGATORIO)
        @Min(value = 1, message = NUMERO_DE_TURMAS_INVALIDO) Integer turmas
) {
}