package ecommerce.articulos.dto;

public class VerificaAccesoResponse {

    private Boolean acceso;
    private String mensaje;

    public VerificaAccesoResponse() {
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