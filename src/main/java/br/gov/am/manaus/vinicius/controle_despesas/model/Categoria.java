package br.gov.am.manaus.vinicius.controle_despesas.model;

import jakarta.persistence.*;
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

    //public

}
