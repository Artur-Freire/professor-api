package com.arturfreire.professor.exception;

public class ProfessorNaoEncontradoException extends RuntimeException {
    public ProfessorNaoEncontradoException(Long id) {
        super("Professor não encontrado " + id);
    }
}
