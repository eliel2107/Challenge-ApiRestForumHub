package br.com.eliel2107.APIRestforumHub.dto;

import jakarta.validation.constraints.NotBlank;

public record DadosCadastroResposta(
        @NotBlank(message = "A mensagem da resposta não pode estar em branco.")
        String mensagem) {
}
