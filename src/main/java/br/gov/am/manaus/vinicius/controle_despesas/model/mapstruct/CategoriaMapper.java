package br.gov.am.manaus.vinicius.controle_despesas.model.mapstruct;

import br.gov.am.manaus.vinicius.controle_despesas.dto.CategoriaResponseDTO;
import br.gov.am.manaus.vinicius.controle_despesas.model.Categoria;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {

    Categoria toCategoria(CategoriaResponseDTO categoriaResponseDTO);

    CategoriaResponseDTO toCategoriaResponseDTO(Categoria categoria);
}
