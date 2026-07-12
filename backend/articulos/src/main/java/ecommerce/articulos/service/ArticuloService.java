package ecommerce.articulos.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ecommerce.articulos.client.ComprasClient;
import ecommerce.articulos.client.UsuariosClient;
import ecommerce.articulos.dto.AltaArticuloCompraRequest;
import ecommerce.articulos.dto.AltaArticuloRequest;
import ecommerce.articulos.dto.ApiResponse;
import ecommerce.articulos.dto.ConsultaArticuloResponse;
import ecommerce.articulos.model.Articulo;
import ecommerce.articulos.model.FotoArticulo;
import ecommerce.articulos.repository.ArticuloRepository;
import ecommerce.articulos.repository.FotoArticuloRepository;

@Service
public class ArticuloService {

    private final ArticuloRepository articuloRepository;
    private final FotoArticuloRepository fotoArticuloRepository;
    private final UsuariosClient usuariosClient;
    private final ComprasClient comprasClient;

    public ArticuloService(
            ArticuloRepository articuloRepository,
            FotoArticuloRepository fotoArticuloRepository,
            UsuariosClient usuariosClient,
            ComprasClient comprasClient) {

        this.articuloRepository = articuloRepository;
        this.fotoArticuloRepository = fotoArticuloRepository;
        this.usuariosClient = usuariosClient;
        this.comprasClient = comprasClient;
    }

    @Transactional
    public ApiResponse altaArticulo(AltaArticuloRequest request) {

        if (!usuariosClient.verificaAcceso(
                request.getIdUsuario(),
                request.getToken())) {

            return new ApiResponse("Acceso denegado");
        }

        Articulo articulo = new Articulo();

        articulo.setNombre(request.getNombre());
        articulo.setDescripcion(request.getDescripcion());
        articulo.setPrecio(request.getPrecio());

        articuloRepository.save(articulo);

        FotoArticulo foto = new FotoArticulo();

        foto.setIdArticulo(articulo.getIdArticulo());
        foto.setFoto(request.getFoto());

        fotoArticuloRepository.save(foto);

        AltaArticuloCompraRequest compra = new AltaArticuloCompraRequest();

        compra.setIdArticulo(articulo.getIdArticulo());
        compra.setCantidad(request.getCantidad());
        compra.setIdUsuario(request.getIdUsuario());
        compra.setToken(request.getToken());

        try {

            ApiResponse respuestaCompras =
                    comprasClient.altaArticulo(compra);

            if (!"OK".equals(respuestaCompras.getMensaje())) {
                return respuestaCompras;
            }

        } catch (Exception e) {

            return new ApiResponse(
                    "Error al comunicarse con el microservicio de compras");
        }

        return new ApiResponse("OK");
    }

    public List<ConsultaArticuloResponse> consultaArticulos(
            String palabra,
            Integer idUsuario,
            String token) {

        if (!usuariosClient.verificaAcceso(idUsuario, token)) {
            throw new RuntimeException("Acceso denegado");
        }

        List<Articulo> articulos =
                articuloRepository
                        .findByNombreContainingIgnoreCaseOrDescripcionContainingIgnoreCase(
                                palabra,
                                palabra);

        List<ConsultaArticuloResponse> respuesta = new ArrayList<>();

        for (Articulo articulo : articulos) {

            ConsultaArticuloResponse dto =
                    new ConsultaArticuloResponse();

            dto.setIdArticulo(articulo.getIdArticulo());
            dto.setNombre(articulo.getNombre());
            dto.setDescripcion(articulo.getDescripcion());
            dto.setPrecio(articulo.getPrecio());

            Optional<FotoArticulo> foto =
                    fotoArticuloRepository.findByIdArticulo(
                            articulo.getIdArticulo());

            foto.ifPresent(value -> dto.setFoto(value.getFoto()));

            respuesta.add(dto);
        }

        return respuesta;
    }
}