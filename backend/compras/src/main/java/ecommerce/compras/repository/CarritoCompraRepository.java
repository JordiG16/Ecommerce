package ecommerce.compras.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import ecommerce.compras.model.CarritoCompra;
import ecommerce.compras.model.CarritoCompraId;

public interface CarritoCompraRepository extends JpaRepository<CarritoCompra, CarritoCompraId> {

    Optional<CarritoCompra> findByIdUsuarioAndIdArticulo(
            Integer idUsuario,
            Integer idArticulo);

    List<CarritoCompra> findByIdUsuario(Integer idUsuario);

    void deleteByIdUsuarioAndIdArticulo(
            Integer idUsuario,
            Integer idArticulo);

    void deleteByIdUsuario(Integer idUsuario);
    

}