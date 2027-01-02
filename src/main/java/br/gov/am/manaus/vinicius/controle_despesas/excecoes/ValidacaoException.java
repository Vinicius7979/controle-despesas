package br.gov.am.manaus.vinicius.controle_despesas.excecoes;

public class ValidacaoException extends RuntimeException {
    public ValidacaoException(String message) {
        super(message);
    }
}
