package br.com.eliel2107.APIRestforumHub.repository;

import br.com.eliel2107.APIRestforumHub.model.Resposta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RespostaRepository extends JpaRepository<Resposta, Long> {

    List<Resposta> findByTopicoId(Long idTopico);
}