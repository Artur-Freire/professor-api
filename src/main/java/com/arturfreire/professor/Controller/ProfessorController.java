package com.arturfreire.professor.Controller;


import com.arturfreire.professor.dto.ProfessorRequestDTO;
import com.arturfreire.professor.dto.ProfessorResponseDTO;
import com.arturfreire.professor.services.ProfessorServices;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/professor")
public class ProfessorController {

    private final ProfessorServices service;

    public ProfessorController(ProfessorServices service) {
        this.service = service;
    }

    @GetMapping
    public List<ProfessorResponseDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ProfessorResponseDTO buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<ProfessorResponseDTO> criar(@Valid @RequestBody ProfessorRequestDTO request) {
        ProfessorResponseDTO criado = service.criar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @PutMapping("/{id}")
    public ProfessorResponseDTO atualizar(@PathVariable Long id,
                                          @Valid @RequestBody ProfessorRequestDTO request) {
        return service.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
