package com.arturfreire.professor.services;

import com.arturfreire.professor.dto.ProfessorRequestDTO;
import com.arturfreire.professor.dto.ProfessorResponseDTO;
import com.arturfreire.professor.exception.ProfessorDuplicadoException;
import com.arturfreire.professor.exception.ProfessorNaoEncontradoException;
import com.arturfreire.professor.model.Professor;
import com.arturfreire.professor.repository.ProfessorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfessorServices {

    private final ProfessorRepository repository;

    public ProfessorServices(ProfessorRepository repository) {
        this.repository = repository;
    }

    public List<ProfessorResponseDTO> listar() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public ProfessorResponseDTO buscarPorId(Long id) {
        return toResponse(buscarEntidade(id));
    }

    public ProfessorResponseDTO criar(ProfessorRequestDTO request) {
        if (repository.existsByCpfAndIdNot(
                request.cpf())) {
            throw new ProfessorDuplicadoException(
                    "Já existe esse professor  " + request.cpf() + " " );
        }
        Professor professor = new Professor();
        preencher(professor, request);
        return toResponse(repository.save(professor));
    }

    public ProfessorResponseDTO atualizar(Long id, ProfessorRequestDTO request) {
        if (repository.existsByCpfAndIdNot(
                request.cpf())) {
            throw new ProfessorDuplicadoException(
                    "Já existe esse professor  " + request.cpf() + " " );
        }
        Professor professor = buscarEntidade(id);
        preencher(professor, request);
        return toResponse(repository.save(professor));
    }

    public void deletar(Long id) {
        Professor professor = buscarEntidade(id);
        repository.delete(professor);
    }

    private Professor buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProfessorNaoEncontradoException(id));
    }

    private void preencher(Professor professor, ProfessorRequestDTO request) {
        professor.setNome(request.nome());
        professor.setCpf(request.cpf());
        professor.setSalario(request.salario());
        professor.setTurmas(request.turmas());
    }

    private ProfessorResponseDTO toResponse(Professor professor) {
        return new ProfessorResponseDTO(professor.getId(), professor.getNome(), professor.getCpf(),
                professor.getSalario(), professor.getTurmas());
    }
}
