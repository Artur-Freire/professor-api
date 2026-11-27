package com.arturfreire.professor.dto;

import java.math.BigDecimal;

public record ProfessorResponseDTO(
        Long id,
        String nome,
        String cpf,
        BigDecimal salario,
        Integer turmas) {}

