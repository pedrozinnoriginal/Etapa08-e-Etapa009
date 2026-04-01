
package Etapa08.Etapa08ProjetoIntegrador.security;

import Etapa08.Etapa08ProjetoIntegrador.repositories.UsuarioRepository;
import Etapa08.Etapa08ProjetoIntegrador.models.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;


/**
 *
 * @author Pedro
 */

@Service
public class UsuarioService implements UserDetailsService {

    @Autowired
private UsuarioRepository repository;

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        Usuario usuario = repository.findByLogin(login);
        if (usuario == null) {
            throw new UsernameNotFoundException("Usuário não encontrado!");
        }
        
        return User.builder()
            .username(usuario.getLogin())
            .password(usuario.getSenha())
            .roles(usuario.getPapel()) // ADMIN ou ATENDENTE
            .build();
    }
}