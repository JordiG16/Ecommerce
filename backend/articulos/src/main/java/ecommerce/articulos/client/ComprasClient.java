package ecommerce.articulos.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import ecommerce.articulos.dto.AltaArticuloCompraRequest;
import ecommerce.articulos.dto.ApiResponse;

@Component
public class ComprasClient {

    private final RestClient restClient;

    public ComprasClient() {

        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8082")
                .build();

    }

    public ApiResponse altaArticulo(AltaArticuloCompraRequest request){

        return restClient.post()
                .uri("/compras/alta_articulo")
                .body(request)
                .retrieve()
                .body(ApiResponse.class);

    }

}