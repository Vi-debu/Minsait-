package br.com.indra.jp_capacitacao_2026.repository;

import org.hibernate.mapping.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Rewiew {
    default Review save(Review review) {
        return null;
    }

    List<Review> findByProductId(Object productId);

    public interface ReviewRepository extends JpaRepository<Review, Long> {

        boolean existsByProductIdAndPedidoId(Long productId, Long pedidoId);

        default List<Review> findByProductId(Long productId) {
            return null;
        }
    }
}
