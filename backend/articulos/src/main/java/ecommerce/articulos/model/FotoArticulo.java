package ecommerce.articulos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "fotos_articulos")
public class FotoArticulo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_foto")
    private Integer idFoto;

    @Lob
    @Column(name = "foto", nullable = false)
    private byte[] foto;

    @Column(name = "id_articulo", nullable = false)
    private Integer idArticulo;

    public FotoArticulo() {
    }

    public Integer getIdFoto() {
        return idFoto;
    }

    public void setIdFoto(Integer idFoto) {
        this.idFoto = idFoto;
    }

    public byte[] getFoto() {
        return foto;
    }

    public void setFoto(byte[] foto) {
        this.foto = foto;
    }

    public Integer getIdArticulo() {
        return idArticulo;
    }

    public void setIdArticulo(Integer idArticulo) {
        this.idArticulo = idArticulo;
    }
}