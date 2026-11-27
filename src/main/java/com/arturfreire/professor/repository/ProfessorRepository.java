package com.arturfreire.professor.repository;

import com.arturfreire.professor.model.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {
        boolean existsByCpf(String cpf);
        boolean existsByCpfAndIdNot(String cpf);

}
