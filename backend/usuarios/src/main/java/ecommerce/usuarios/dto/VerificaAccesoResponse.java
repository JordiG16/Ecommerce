package ecommerce.usuarios.dto;

public class VerificaAccesoResponse {

    private Boolean acceso;
    private String mensaje;

    public VerificaAccesoResponse() {
    }

    // Respuesta correcta
    public VerificaAccesoResponse(Boolean acceso) {
        this.acceso = acceso;
    }

    // Respuesta de error
    public VerificaAccesoResponse(String mensaje) {
        this.mensaje = mensaje;
    }

    public Boolean getAcceso() {
        return acceso;
    }

    public void setAcceso(Boolean acceso) {
        this.acceso = acceso;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}