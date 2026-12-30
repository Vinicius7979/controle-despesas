package br.gov.am.manaus.vinicius.controle_despesas;

import br.gov.am.manaus.vinicius.controle_despesas.model.Categoria;
import br.gov.am.manaus.vinicius.controle_despesas.repository.CategoriaRepository;
import br.gov.am.manaus.vinicius.controle_despesas.service.CategoriaService;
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
            log.info("Foi adicionado com sucesso");
        }catch (DataIntegrityViolationException e) {
            log.error("deu erro");
        }
        return categoria;
    }

    @Override
    public Categoria buscarPorUuid(UUID uuid) {
        return null;
    }
}
