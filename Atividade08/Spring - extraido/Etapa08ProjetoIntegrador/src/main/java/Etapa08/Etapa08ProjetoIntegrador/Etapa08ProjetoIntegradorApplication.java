package Etapa08.Etapa08ProjetoIntegrador; 

import Etapa08.Etapa08ProjetoIntegrador.models.Usuario;
import Etapa08.Etapa08ProjetoIntegrador.repositories.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Etapa08ProjetoIntegradorApplication {

    public static void main(String[] args) {
        SpringApplication.run(Etapa08ProjetoIntegradorApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(UsuarioRepository repository) {
        return args -> {
            if (repository.findByLogin("admin") == null) {
                Usuario admin = new Usuario();
                admin.setLogin("admin");
                admin.setSenha("123");
                admin.setPapel("ADMIN");
                repository.save(admin);
            }
            
            if (repository.findByLogin("atendente") == null) {
                Usuario atendente = new Usuario();
                atendente.setLogin("atendente");
                atendente.setSenha("123");
                atendente.setPapel("ATENDENTE");
                repository.save(atendente);
            }
        };
    }
}