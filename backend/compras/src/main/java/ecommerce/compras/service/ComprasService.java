package ecommerce.compras.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ecommerce.compras.client.ArticulosClient;
import ecommerce.compras.client.UsuariosClient;
import ecommerce.compras.dto.*;
import ecommerce.compras.model.CarritoCompra;
import ecommerce.compras.model.Stock;
import ecommerce.compras.repository.CarritoCompraRepository;
import ecommerce.compras.repository.StockRepository;
import java.util.ArrayList;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ComprasService {

    private final StockRepository stockRepository;
    private final CarritoCompraRepository carritoRepository;
    private final UsuariosClient usuariosClient;
    private final ArticulosClient articulosClient;

    public ComprasService(
        StockRepository stockRepository,
        CarritoCompraRepository carritoRepository,
        UsuariosClient usuariosClient,
        ArticulosClient articulosClient) {

        this.stockRepository = stockRepository;
        this.carritoRepository = carritoRepository;
        this.usuariosClient = usuariosClient;
        this.articulosClient = articulosClient;
    }

    @Transactional
    public ApiResponse altaArticulo(AltaArticuloRequest request){

        if(!usuariosClient.verificaAcceso(
                request.getIdUsuario(),
                request.getToken())){

            return new ApiResponse("Acceso denegado");
        }

        Stock stock = new Stock();

        stock.setIdArticulo(request.getIdArticulo());
        stock.setCantidad(request.getCantidad());

        stockRepository.save(stock);

        return new ApiResponse("OK");
    }

    @Transactional
    public ApiResponse compraArticulo(CompraArticuloRequest request){

        if(!usuariosClient.verificaAcceso(
                request.getIdUsuario(),
                request.getToken())){

            return new ApiResponse("Acceso denegado");
        }

        Optional<Stock> stockOpt =
                stockRepository.findByIdArticulo(
                        request.getIdArticulo());

        if(stockOpt.isEmpty()){

            return new ApiResponse("Artículo inexistente");

        }

        Stock stock = stockOpt.get();

        if(request.getCantidad() > stock.getCantidad()){

            return new ApiResponse(
                    "No hay suficientes artículos en el stock");

        }

        Optional<CarritoCompra> carritoOpt =
                carritoRepository.findByIdUsuarioAndIdArticulo(
                        request.getIdUsuario(),
                        request.getIdArticulo());

        if(carritoOpt.isPresent()){

            CarritoCompra carrito = carritoOpt.get();

            carrito.setCantidad(
                    carrito.getCantidad()
                    + request.getCantidad());

            carritoRepository.save(carrito);

        }else{

            CarritoCompra carrito = new CarritoCompra();

            carrito.setIdUsuario(request.getIdUsuario());

            carrito.setIdArticulo(request.getIdArticulo());

            carrito.setCantidad(request.getCantidad());

            carritoRepository.save(carrito);

        }

        stock.setCantidad(
                stock.getCantidad()
                - request.getCantidad());

        stockRepository.save(stock);

        return new ApiResponse("OK");
    }

    @Transactional
    public ApiResponse eliminarArticuloCarrito(
            EliminarArticuloRequest request){

        if(!usuariosClient.verificaAcceso(
                request.getIdUsuario(),
                request.getToken())){

            return new ApiResponse("Acceso denegado");
        }

        Optional<CarritoCompra> carritoOpt =
                carritoRepository.findByIdUsuarioAndIdArticulo(
                        request.getIdUsuario(),
                        request.getIdArticulo());

        if(carritoOpt.isEmpty()){

            return new ApiResponse("El artículo no existe en el carrito");
        }

        CarritoCompra carrito = carritoOpt.get();

        Optional<Stock> stockOpt =
                stockRepository.findByIdArticulo(
                        request.getIdArticulo());

        if(stockOpt.isEmpty()){

            return new ApiResponse("Artículo inexistente");
        }

        Stock stock = stockOpt.get();

        stock.setCantidad(
                stock.getCantidad()
                + carrito.getCantidad());

        stockRepository.save(stock);

        carritoRepository.delete(carrito);

        return new ApiResponse("OK");
    }

    @Transactional
    public ApiResponse eliminarCarrito(
            EliminarCarritoRequest request){

        // Verificar acceso
        if (!usuariosClient.verificaAcceso(
                request.getIdUsuario(),
                request.getToken())) {

            return new ApiResponse("Acceso denegado");
        }

        // Obtener todos los artículos del carrito
        List<CarritoCompra> carrito =
                carritoRepository.findByIdUsuario(
                        request.getIdUsuario());

        // Regresar cada cantidad al stock
        for (CarritoCompra item : carrito) {

            Optional<Stock> stockOpt =
                    stockRepository.findByIdArticulo(
                            item.getIdArticulo());

            if (stockOpt.isPresent()) {

                Stock stock = stockOpt.get();

                stock.setCantidad(
                        stock.getCantidad()
                        + item.getCantidad());

                stockRepository.save(stock);
            }
        }

        // Eliminar todo el carrito
        carritoRepository.deleteByIdUsuario(
                request.getIdUsuario());

        return new ApiResponse("OK");
    }
    
        public List<ConsultaCarritoResponse> consultaCarrito(
            Integer idUsuario,
            String token) {

        if (!usuariosClient.verificaAcceso(idUsuario, token)) {
            throw new RuntimeException("Acceso denegado");
        }

        List<CarritoCompra> carrito =
                carritoRepository.findByIdUsuario(idUsuario);

        List<ConsultaArticuloResponse> articulos =
                articulosClient.consultaArticulos(
                        "",
                        idUsuario,
                        token);

        Map<Integer, ConsultaArticuloResponse> mapaArticulos =
                articulos.stream()
                        .collect(Collectors.toMap(
                                ConsultaArticuloResponse::getIdArticulo,
                                articulo -> articulo));

        List<ConsultaCarritoResponse> respuesta =
                new ArrayList<>();

        for (CarritoCompra item : carrito) {

            ConsultaArticuloResponse articulo =
                    mapaArticulos.get(item.getIdArticulo());

            if (articulo == null) {
                continue;
            }

            ConsultaCarritoResponse dto =
                    new ConsultaCarritoResponse();

            dto.setIdArticulo(articulo.getIdArticulo());
            dto.setFoto(articulo.getFoto());
            dto.setNombre(articulo.getNombre());
            dto.setPrecio(articulo.getPrecio());
            dto.setCantidad(item.getCantidad());

            respuesta.add(dto);
        }

        return respuesta;
    }
}