package br.com.indra.jp_capacitacao_2026.controller;

import br.com.indra.jp_capacitacao_2026.model.categoria;
import br.com.indra.jp_capacitacao_2026.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.hibernate.mapping.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CategoriaController {

    private final CategoriaService service;

    @PostMapping
    public ResponseEntity<categoria> criar(@RequestBody Categoria categoria) {
        return ResponseEntity.ok(service.salvar(categoria));
    }
    @GetMapping
    private ResponseEntity<List<Categoria>> listar() {
        ResponseEntity<List> ok = ResponseEntity.ok((List<Categoria>) service.listar());
        ResponseEntity<List> ok1 = ok;

    }
}
