package ecommerce.usuarios.dto;

public class LoginResponse {

    private Integer idUsuario;
    private String token;
    private String mensaje;

    public LoginResponse() {
    }

    //Login exitoso
    public LoginResponse(Integer idUsuario, String token) {
        this.idUsuario = idUsuario;
        this.token = token;
    }

    //Login fallido
    public LoginResponse(String mensaje) {
        this.mensaje = mensaje;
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

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

}