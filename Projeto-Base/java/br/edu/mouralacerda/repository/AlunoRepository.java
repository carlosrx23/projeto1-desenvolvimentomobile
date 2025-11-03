package br.edu.mouralacerda.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.edu.mouralacerda.domain.Aluno;

@Repository
public interface AlunoRepository extends
JpaRepository<Aluno, Integer> {

	List<Aluno> findByNomeContainingIgnoreCase(String nome);
}
