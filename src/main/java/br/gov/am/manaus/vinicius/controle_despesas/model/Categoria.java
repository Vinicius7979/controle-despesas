package br.gov.am.manaus.vinicius.controle_despesas.model;

import br.gov.am.manaus.vinicius.controle_despesas.dto.CategoriaCadastroDTO;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "categoria", schema = "despesas")
public class Categoria {

    @Id
    @SequenceGenerator(name = "categoria_seq", sequenceName = "categoria_seq", allocationSize = 1)
    @GeneratedValue(strategy= GenerationType.SEQUENCE, generator = "categoria_seq")
    private Long id;

    @Column(unique = true, nullable = false)
    private UUID uuid;

    @Column(nullable = false)
    private String nome;

    @Enumerated(EnumType.STRING)
    private TipoLancamento tipoLancamento;

    public Categoria(@Valid CategoriaCadastroDTO dados) {
        this.uuid = UUID.randomUUID();
        this.nome = dados.nome();
        this.tipoLancamento = dados.tipoLancamento();
    }

    public String toString() {
        return "Categoria{" +
                ", nome= '" + nome + '\'' +
                "}";
    }

}
