package ecommerce.compras.dto;

public class VerificaAccesoResponse {

    private boolean acceso;
    private String mensaje;

    public VerificaAccesoResponse() {
    }

    public boolean isAcceso() {
        return acceso;
    }

    public void setAcceso(boolean acceso) {
        this.acceso = acceso;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}