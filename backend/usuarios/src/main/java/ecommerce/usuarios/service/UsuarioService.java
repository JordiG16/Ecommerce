package ecommerce.usuarios.service;

import ecommerce.usuarios.dto.AltaUsuarioRequest;
import ecommerce.usuarios.model.Usuario;
import ecommerce.usuarios.dto.ApiResponse;
import ecommerce.usuarios.dto.LoginRequest;
import ecommerce.usuarios.dto.LoginResponse;
import ecommerce.usuarios.repository.UsuarioRepository;
import java.util.Optional;
import ecommerce.usuarios.dto.VerificaAccesoResponse;

import org.springframework.stereotype.Service;
import ecommerce.usuarios.util.TokenUtil;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public ApiResponse altaUsuario(AltaUsuarioRequest request){
        Usuario usuarioExistente = usuarioRepository.findByEmail(request.getEmail());
        
        if (usuarioExistente != null) {
           return new ApiResponse("El correo ya existe");
        }
            Usuario usuario = new Usuario();
            usuario.setEmail(request.getEmail());
            usuario.setPassword(request.getPassword());
            usuario.setNombre(request.getNombre());
            usuario.setApellidos(request.getApellidos());
            usuarioRepository.save(usuario);
            return new ApiResponse("OK"); 
    }



    public LoginResponse login(LoginRequest request){
        Optional<Usuario> loginExiste= usuarioRepository.findByEmailAndPassword(request.getEmail(),request.getPassword());
          
        if(loginExiste.isEmpty()){
             return new LoginResponse("Acceso denegado");
        }   
        Usuario usuario = loginExiste.get();
        String token = TokenUtil.generarToken();

        usuario.setToken(token);
        usuarioRepository.save(usuario);
        return new LoginResponse(
                usuario.getIdUsuario(),
                usuario.getToken()
        );
    }


    public VerificaAccesoResponse verificaAcceso(Integer idUsuario, String token){

        boolean acceso = usuarioRepository.existsByIdUsuarioAndToken(idUsuario, token);
        return new VerificaAccesoResponse(acceso);
    }      
}