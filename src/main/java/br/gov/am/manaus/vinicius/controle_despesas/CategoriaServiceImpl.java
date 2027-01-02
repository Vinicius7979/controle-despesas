package br.gov.am.manaus.vinicius.controle_despesas;

import br.gov.am.manaus.vinicius.controle_despesas.model.Categoria;
import br.gov.am.manaus.vinicius.controle_despesas.repository.CategoriaRepository;
import br.gov.am.manaus.vinicius.controle_despesas.service.CategoriaService;
import br.gov.am.manaus.vinicius.controle_despesas.util.Constantes;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Slf4j
@Service
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    @Transactional
    public Categoria adicionar(Categoria categoria) throws DataIntegrityViolationException {
        try {
            categoria =  categoriaRepository.save(categoria);
            log.info(Constantes.CATEGORIA_MSG_ADICIONADA + "{}", categoria);
        }catch (DataIntegrityViolationException e) {
            log.error(Constantes.CATEGORIA_MSG_FALHA_AO_ADICIONAR + ": " + e.getMessage());
            throw e;
        }
        return categoria;
    }

    @Override
    public Categoria buscarPorUuid(UUID uuid) {
        return null;
    }

//    public void validar(Categoria categoria) {
//        if (categoria.getNome() == null || categoria.getNome() == "") {
//            log.error(Constantes.CATEGORIA_MSG_VALIDACAO_CAMPO_INVALIDO + "{}", categoria);
//        }
//    }
}
