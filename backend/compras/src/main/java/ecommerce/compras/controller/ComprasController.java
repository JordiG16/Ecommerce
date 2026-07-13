package ecommerce.compras.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ecommerce.compras.dto.*;
import ecommerce.compras.service.ComprasService;

@RestController
@RequestMapping("/compras")
public class ComprasController {

    private final ComprasService comprasService;

    public ComprasController(ComprasService comprasService) {
        this.comprasService = comprasService;
    }

    @PostMapping("/alta_articulo")
    public ResponseEntity<ApiResponse> altaArticulo(
            @RequestBody AltaArticuloRequest request){

        ApiResponse respuesta =
                comprasService.altaArticulo(request);

        if(!"OK".equals(respuesta.getMensaje())){
            return ResponseEntity
                    .badRequest()
                    .body(respuesta);
        }

        return ResponseEntity.ok(respuesta);
    }

    @PutMapping("/compra_articulo")
    public ResponseEntity<ApiResponse> compraArticulo(
            @RequestBody CompraArticuloRequest request){

        ApiResponse respuesta =
                comprasService.compraArticulo(request);

        if(!"OK".equals(respuesta.getMensaje())){
            return ResponseEntity
                    .badRequest()
                    .body(respuesta);
        }

        return ResponseEntity.ok(respuesta);
    }

    @DeleteMapping("/elimina_articulo_carrito_compra")
    public ResponseEntity<ApiResponse> eliminarArticulo(
            @RequestBody EliminarArticuloRequest request){

        ApiResponse respuesta =
                comprasService.eliminarArticuloCarrito(request);

        if(!"OK".equals(respuesta.getMensaje())){
            return ResponseEntity
                    .badRequest()
                    .body(respuesta);
        }

        return ResponseEntity.ok(respuesta);
    }

    @DeleteMapping("/elimina_carrito_compra")
    public ResponseEntity<ApiResponse> eliminarCarrito(
        @RequestBody EliminarCarritoRequest request){

    ApiResponse respuesta =
            comprasService.eliminarCarrito(request);

    if(!"OK".equals(respuesta.getMensaje())){
        return ResponseEntity
                .badRequest()
                .body(respuesta);
    }

    return ResponseEntity.ok(respuesta);
    }


    @GetMapping("/consulta_carrito")
    public ResponseEntity<?> consultaCarrito(
            @RequestParam Integer idUsuario,
            @RequestParam String token) {

        try {

            return ResponseEntity.ok(
                    comprasService.consultaCarrito(
                            idUsuario,
                            token));

        } catch (RuntimeException e) {

            return ResponseEntity
                    .badRequest()
                    .body(new ApiResponse(e.getMessage()));
        }
    }

}