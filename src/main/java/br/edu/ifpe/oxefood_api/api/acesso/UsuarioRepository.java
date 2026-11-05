package br.edu.ifpe.oxefood_api.api.acesso;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;



public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByUsername(String username);

}
