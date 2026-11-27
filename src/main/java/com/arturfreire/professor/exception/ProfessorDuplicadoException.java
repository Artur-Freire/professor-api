package com.arturfreire.professor.exception;

public class ProfessorDuplicadoException extends RuntimeException {
    public ProfessorDuplicadoException(String mensagem) {
        super(mensagem);
    }
}
