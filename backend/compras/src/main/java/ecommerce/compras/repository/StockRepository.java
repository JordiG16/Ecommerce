package ecommerce.compras.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import ecommerce.compras.model.Stock;

public interface StockRepository extends JpaRepository<Stock, Integer> {
    Optional<Stock> findByIdArticulo(Integer idArticulo);
}