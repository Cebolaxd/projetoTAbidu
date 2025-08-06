package com.cebola.NovoTa.domain.Repository;

import com.cebola.NovoTa.domain.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
}
