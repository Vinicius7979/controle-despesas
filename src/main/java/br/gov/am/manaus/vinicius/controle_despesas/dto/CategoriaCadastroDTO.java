package br.gov.am.manaus.vinicius.controle_despesas.dto;

import br.gov.am.manaus.vinicius.controle_despesas.model.TipoLancamento;
import jakarta.validation.constraints.NotBlank;

public record CategoriaCadastroDTO(@NotBlank String nome, TipoLancamento tipoLancamento) {
    public CategoriaCadastroDTO(String nome, TipoLancamento tipoLancamento) {
        this.nome = nome;
        this.tipoLancamento = tipoLancamento;
    }
}
