package br.com.eliel2107.APIRestforumHub.dto;

import br.com.eliel2107.APIRestforumHub.model.StatusTopico;

public record DadosAtualizacaoTopico(
        String titulo,
        String mensagem,
        StatusTopico status) {
}
