package ecommerce.compras.model;

import java.io.Serializable;
import java.util.Objects;

public class CarritoCompraId implements Serializable {

    private Integer idUsuario;
    private Integer idArticulo;

    public CarritoCompraId() {
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CarritoCompraId)) return false;

        CarritoCompraId that = (CarritoCompraId) o;

        return Objects.equals(idUsuario, that.idUsuario)
                && Objects.equals(idArticulo, that.idArticulo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idUsuario, idArticulo);
    }
}