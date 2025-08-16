package br.com.eliel2107.APIRestforumHub.infra.exception;

public class ValidacaoTokenException extends RuntimeException {
    public ValidacaoTokenException(String message) {
        super(message);
    }
}