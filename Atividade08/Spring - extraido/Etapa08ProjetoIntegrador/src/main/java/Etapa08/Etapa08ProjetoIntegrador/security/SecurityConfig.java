

package Etapa08.Etapa08ProjetoIntegrador.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 *
 * @author Pedro
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/css/**", "/images/**", "/js/**").permitAll() // Libera as imagens e estilo para todos
                .requestMatchers("/tutor/**").hasRole("ADMIN") // APENAS ADMIN acessa a área do Tutor
                .anyRequest().authenticated() // Qualquer outra página precisa de login
            )
            .formLogin(form -> form
                .loginPage("/login") // Dizemos que a nossa tela de login é aquela que criamos
                .defaultSuccessUrl("/menu", true) // Após logar, vai para o Menu
                .permitAll()
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );

        return http.build();
    }

    //  senhas em texto puro
    // da para usar  BCryptPasswordEncoder.... estou usando assim para facilitar os testes. 
    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance(); 
    }
}

