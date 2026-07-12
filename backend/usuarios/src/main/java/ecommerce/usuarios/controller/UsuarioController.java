package ecommerce.usuarios.controller;

import ecommerce.usuarios.dto.AltaUsuarioRequest;
import ecommerce.usuarios.dto.ApiResponse;
import ecommerce.usuarios.dto.LoginRequest;
import ecommerce.usuarios.dto.LoginResponse;
import ecommerce.usuarios.service.UsuarioService;
import ecommerce.usuarios.dto.VerificaAccesoResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/alta_usuario")
    public ResponseEntity<ApiResponse> altaUsuario(
            @RequestBody AltaUsuarioRequest request) {

        ApiResponse respuesta = usuarioService.altaUsuario(request);

        if ("OK".equals(respuesta.getMensaje())) {
            return ResponseEntity.ok(respuesta);
        }

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(respuesta);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request) {

        LoginResponse respuesta = usuarioService.login(request);

            if (respuesta.getMensaje() != null) {
                return ResponseEntity
                    .badRequest()
                    .body(respuesta);
            }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/verifica_acceso")
        public ResponseEntity<VerificaAccesoResponse> verificaAcceso(
            @RequestParam Integer idUsuario,
            @RequestParam String token){
                VerificaAccesoResponse respuesta =
                        usuarioService.verificaAcceso(
                                idUsuario,
                                token);

        if(respuesta.getMensaje()!=null){
            return ResponseEntity
                    .badRequest()
                    .body(respuesta);

        }
        return ResponseEntity.ok(respuesta);
    }
}