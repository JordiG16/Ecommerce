package ecommerce.usuarios.repository;

import ecommerce.usuarios.model.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    Usuario findByEmail(String email);
    Usuario findByIdUsuarioAndToken(Integer idUsuario, String token);
    Optional<Usuario> findByEmailAndPassword(String email, String password);
    boolean existsByIdUsuarioAndToken(Integer idUsuario, String token);
}