package br.com.indra.jp_capacitacao_2026.repository;

import br.com.indra.jp_capacitacao_2026.model.Produtos;
import org.hibernate.mapping.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {
    default List<Produtos> findByCategoriaId() {
        return findByCategoriaId(null);
    }

    private List<Produtos> findByCategoriaId(Long id) {
        return null;
    }
}