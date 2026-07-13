package ecommerce.compras.dto;

import java.math.BigDecimal;

public class ConsultaArticuloResponse {

    private Integer idArticulo;
    private byte[] foto;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;

    public ConsultaArticuloResponse() {
    }

    public ConsultaArticuloResponse(Integer idArticulo,
                                    byte[] foto,
                                    String nombre,
                                    String descripcion,
                                    BigDecimal precio) {
        this.idArticulo = idArticulo;
        this.foto = foto;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }
}