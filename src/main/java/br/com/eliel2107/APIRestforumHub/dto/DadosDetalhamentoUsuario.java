package br.com.eliel2107.APIRestforumHub.dto;

import br.com.eliel2107.APIRestforumHub.model.Usuario;

public record DadosDetalhamentoUsuario(
        Long id,
        String login
) {
    public DadosDetalhamentoUsuario(Usuario usuario) {
        this(usuario.getId(), usuario.getLogin());
    }
}