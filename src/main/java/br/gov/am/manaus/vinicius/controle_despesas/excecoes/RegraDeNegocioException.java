package br.gov.am.manaus.vinicius.controle_despesas.excecoes;

public class RegraDeNegocioException extends RuntimeException {
    public RegraDeNegocioException(String message) {
        super(message);
    }
}
