package br.com.eliel2107.APIRestforumHub.dto;

import jakarta.validation.constraints.NotBlank;

public record DadosAtualizacaoResposta(
        @NotBlank(message = "A mensagem não pode ficar em branco na atualização.")
        String mensagem) {
}
