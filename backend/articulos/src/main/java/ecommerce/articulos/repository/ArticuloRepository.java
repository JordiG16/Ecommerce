package ecommerce.articulos.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import ecommerce.articulos.model.Articulo;

public interface ArticuloRepository extends JpaRepository<Articulo, Integer> {

    List<Articulo> findByNombreContainingOrDescripcionContaining(
        String nombre,
        String descripcion);
    List<Articulo> findByNombreContainingIgnoreCaseOrDescripcionContainingIgnoreCase(
        String nombre,
        String descripcion);    
}