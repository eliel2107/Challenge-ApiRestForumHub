package br.com.eliel2107.APIRestforumHub.repository;

import br.com.eliel2107.APIRestforumHub.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByLogin(String login);
}