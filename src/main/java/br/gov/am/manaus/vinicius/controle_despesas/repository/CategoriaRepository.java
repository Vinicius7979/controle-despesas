package br.gov.am.manaus.vinicius.controle_despesas.repository;

import br.gov.am.manaus.vinicius.controle_despesas.model.Categoria;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    Optional<Categoria> findByUuid(UUID categoriaUuid);

    @Query(value = "select categoria.* from despesas.categoria", nativeQuery = true)
    List<Categoria> listar(Pageable pageable);
}
