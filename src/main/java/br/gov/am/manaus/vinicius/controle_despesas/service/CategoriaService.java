package br.gov.am.manaus.vinicius.controle_despesas.service;

import br.gov.am.manaus.vinicius.controle_despesas.model.Categoria;
import org.springframework.dao.DataIntegrityViolationException;
import java.util.UUID;

public interface CategoriaService {

    Categoria adicionar(Categoria categoria) throws DataIntegrityViolationException;

    Categoria buscarPorUuid(UUID uuid);

}
