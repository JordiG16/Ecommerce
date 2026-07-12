package ecommerce.articulos.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import ecommerce.articulos.dto.VerificaAccesoResponse;

@Component
public class UsuariosClient {

    private final RestClient restClient;

    public UsuariosClient() {

        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8080")
                .build();

    }

    public boolean verificaAcceso(Integer idUsuario, String token) {

        VerificaAccesoResponse respuesta =
                restClient.get()
                        .uri(uriBuilder -> uriBuilder
                                .path("/usuarios/verifica_acceso")
                                .queryParam("idUsuario", idUsuario)
                                .queryParam("token", token)
                                .build())
                        .retrieve()
                        .body(VerificaAccesoResponse.class);

        return respuesta != null && Boolean.TRUE.equals(respuesta.getAcceso());

    }

}