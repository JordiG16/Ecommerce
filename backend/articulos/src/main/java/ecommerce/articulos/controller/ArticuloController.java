package ecommerce.articulos.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ecommerce.articulos.dto.AltaArticuloRequest;
import ecommerce.articulos.dto.ApiResponse;
import ecommerce.articulos.dto.ConsultaArticuloResponse;
import ecommerce.articulos.service.ArticuloService;

@RestController
@RequestMapping("/articulos")
public class ArticuloController {

    private final ArticuloService articuloService;

    public ArticuloController(ArticuloService articuloService) {
        this.articuloService = articuloService;
    }

    @PostMapping("/alta_articulo")
    public ResponseEntity<ApiResponse> altaArticulo(
            @RequestBody AltaArticuloRequest request){

        ApiResponse respuesta = articuloService.altaArticulo(request);

        if (!"OK".equals(respuesta.getMensaje())) {
            return ResponseEntity
                    .badRequest()
                    .body(respuesta);
        }
        return ResponseEntity.ok(respuesta);
    }
    
    @GetMapping("/consulta_articulos")
    public ResponseEntity<?> consultaArticulos(
            @RequestParam String palabra,
            @RequestParam Integer idUsuario,
            @RequestParam String token){

        try{

            List<ConsultaArticuloResponse> respuesta =
                    articuloService.consultaArticulos(
                            palabra,
                            idUsuario,
                            token);

            return ResponseEntity.ok(respuesta);

        }catch(RuntimeException e){

            return ResponseEntity
                    .badRequest()
                    .body(new ApiResponse(e.getMessage()));

        }

    }

}