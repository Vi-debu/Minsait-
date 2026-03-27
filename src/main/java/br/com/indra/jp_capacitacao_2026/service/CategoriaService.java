package br.com.indra.jp_capacitacao_2026.service;

import br.com.indra.jp_capacitacao_2026.controller.Categoria;
import br.com.indra.jp_capacitacao_2026.model.categoria;
import br.com.indra.jp_capacitacao_2026.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }


    public categoria salvar(Categoria categoria) {


        if (categoria.getNome() == null || categoria.getNome().equals("")) {
            System.out.println("Nome obrigatório");
            return null;
        }


        boolean existe = Boolean.parseBoolean(repository.existsByNomeAndprimeira());


        if (existe) {
            System.out.println("Categoria já existe");
            return null;
        }


        return (categoria) repository.save(categoria);
    }


    public List<categoria> listar() {
        return repository.findAll();
    }
}

