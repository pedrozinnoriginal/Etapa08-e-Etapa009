package Etapa08.Etapa08ProjetoIntegrador.repositories;

import Etapa08.Etapa08ProjetoIntegrador.models.Usuario; 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Pedro
 */

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Usuario findByLogin(String login); 
}