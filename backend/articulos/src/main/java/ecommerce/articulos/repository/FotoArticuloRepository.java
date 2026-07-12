package ecommerce.articulos.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import ecommerce.articulos.model.FotoArticulo;

public interface FotoArticuloRepository extends JpaRepository<FotoArticulo, Integer>{
    Optional<FotoArticulo> findByIdArticulo(Integer idArticulo);
}