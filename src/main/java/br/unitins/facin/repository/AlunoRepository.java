package br.unitins.facin.repository;

import br.unitins.facin.model.Aluno;
import br.unitins.facin.model.Conta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    boolean existsByCpf(String cpf);

    boolean existsByEmail(String email);

    Optional<Aluno> findByCpf(String cpf);

    Optional<Aluno> findByEmail(String email);

    Optional<Aluno> findByConta(Conta conta);

    List<Aluno> findByNomeContainingIgnoreCaseOrderByNomeAsc(String nome);
}
