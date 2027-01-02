package br.gov.am.manaus.vinicius.controle_despesas.excecoes;

public class ObjetoNaoEncontradoException extends RuntimeException {
    public ObjetoNaoEncontradoException(String message) {
        super(message);
    }
}
