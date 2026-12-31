package br.gov.am.manaus.vinicius.controle_despesas.controller;

import br.gov.am.manaus.vinicius.controle_despesas.dto.CategoriaCadastroDTO;
import br.gov.am.manaus.vinicius.controle_despesas.model.Categoria;
import br.gov.am.manaus.vinicius.controle_despesas.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/categoria")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @PostMapping
    public ResponseEntity<Object> adicionar(@RequestBody @Valid CategoriaCadastroDTO dados){
        Categoria categoria = this.categoriaService.adicionar(new Categoria(dados));
        return ResponseEntity.ok().body(categoria);
    }
}
