package ecommerce.compras.dto;

import java.math.BigDecimal;

public class ConsultaCarritoResponse {

    private Integer idArticulo;
    private byte[] foto;
    private String nombre;
    private BigDecimal precio;
    private Integer cantidad;

    public ConsultaCarritoResponse() {
    }

    public ConsultaCarritoResponse(Integer idArticulo,
                                   byte[] foto,
                                   String nombre,
                                   BigDecimal precio,
                                   Integer cantidad) {

        this.idArticulo = idArticulo;
        this.foto = foto;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public Integer getIdArticulo() {
        return idArticulo;
    }

    public void setIdArticulo(Integer idArticulo) {
        this.idArticulo = idArticulo;
    }

    public byte[] getFoto() {
        return foto;
    }

    public void setFoto(byte[] foto) {
        this.foto = foto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }
}