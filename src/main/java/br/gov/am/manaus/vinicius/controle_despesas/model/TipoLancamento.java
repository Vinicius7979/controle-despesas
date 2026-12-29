package br.gov.am.manaus.vinicius.controle_despesas.model;

public enum TipoLancamento {

    RECEITA("Receita"),
    DESPESA("Despesa");

    private String descricao;

    TipoLancamento(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
