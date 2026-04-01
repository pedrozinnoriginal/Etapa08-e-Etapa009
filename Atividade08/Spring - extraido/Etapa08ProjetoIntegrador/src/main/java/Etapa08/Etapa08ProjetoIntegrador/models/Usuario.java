package Etapa08.Etapa08ProjetoIntegrador.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 *
 * @author Pedro
 */

@Entity
@Table(name = "usuario") // Diz ao Spring que esta classe representa a tabela 'usuario'
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String login;
    private String senha;
    
    // O papel definirá se é ADMIN ou ATENDENTE
    private String papel; 

    // Construtor vazio (obrigatório para o JPA)
    public Usuario() {
    }

    // ==========================================
    // GETTERS E SETTERS (Para ler e gravar dados)
    // ==========================================
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getPapel() {
        return papel;
    }

    public void setPapel(String papel) {
        this.papel = papel;
    }
}