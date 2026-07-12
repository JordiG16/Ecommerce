package ecommerce.compras.model;

import jakarta.persistence.*;

@Entity
@Table(
    name = "carrito_compra",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {
            "id_usuario",
            "id_articulo"
        })
    }
)
@IdClass(CarritoCompraId.class)
public class CarritoCompra {

    @Id
    @Column(name = "id_usuario")
    private Integer idUsuario;

    @Id
    @Column(name = "id_articulo")
    private Integer idArticulo;

    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;

    public CarritoCompra() {
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Integer getIdArticulo() {
        return idArticulo;
    }

    public void setIdArticulo(Integer idArticulo) {
        this.idArticulo = idArticulo;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }
}