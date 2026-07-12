package ecommerce.compras.dto;

public class EliminarCarritoRequest {

    private Integer idUsuario;
    private String token;

    public EliminarCarritoRequest() {
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}