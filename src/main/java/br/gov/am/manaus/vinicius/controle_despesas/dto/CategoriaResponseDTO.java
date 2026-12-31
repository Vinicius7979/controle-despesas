package br.gov.am.manaus.vinicius.controle_despesas.dto;

import br.gov.am.manaus.vinicius.controle_despesas.model.TipoLancamento;

public record CategoriaResponseDTO(String nome, TipoLancamento tipo) {
}
