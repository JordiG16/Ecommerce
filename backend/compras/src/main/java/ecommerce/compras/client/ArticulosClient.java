package ecommerce.compras.client;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import ecommerce.compras.dto.ConsultaArticuloResponse;

@Component
public class ArticulosClient {

    private final RestClient restClient;

    public ArticulosClient() {

        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8081")
                .build();
    }

    public List<ConsultaArticuloResponse> consultaArticulos(
            String palabra,
            Integer idUsuario,
            String token) {

        ConsultaArticuloResponse[] respuesta =
                restClient.get()
                        .uri(uriBuilder -> uriBuilder
                                .path("/articulos/consulta_articulos")
                                .queryParam("palabra", palabra)
                                .queryParam("idUsuario", idUsuario)
                                .queryParam("token", token)
                                .build())
                        .retrieve()
                        .body(ConsultaArticuloResponse[].class);

        return Arrays.asList(respuesta);
    }
}