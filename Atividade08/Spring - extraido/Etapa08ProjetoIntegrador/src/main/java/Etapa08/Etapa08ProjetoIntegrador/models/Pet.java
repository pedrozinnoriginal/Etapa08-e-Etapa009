package Etapa08.Etapa08ProjetoIntegrador.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

/**
 *
 * @author Pedro
 */

@Entity
@Table(name = "cadastropet")
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Campos básicos
    private String nome;
    private Double peso;
    private String raca;
    private Integer idade; // Mantido

    // Campos de Saúde 
    private String vacina; 
    private String vencimentoVacina; // Usando String para simplificar o datetime-local do HTML

    private String vermifugo;
    private String vencimentoVermifugo;

    private String controlePraga;

    // Campo de Observação (Novo, Textarea)
    @Column(length = 500) // Limite maior para observações
    private String observacao;

    public Pet() {}

    // Getters e Setters Completos
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Double getPeso() { return peso; }
    public void setPeso(Double peso) { this.peso = peso; }
    public String getRaca() { return raca; }
    public void setRaca(String raca) { this.raca = raca; }
    public Integer getIdade() { return idade; }
    public void setIdade(Integer idade) { this.idade = idade; }
    public String getVacina() { return vacina; }
    public void setVacina(String vacina) { this.vacina = vacina; }
    public String getVencimentoVacina() { return vencimentoVacina; }
    public void setVencimentoVacina(String vencimentoVacina) { this.vencimentoVacina = vencimentoVacina; }
    public String getVermifugo() { return vermifugo; }
    public void setVermifugo(String vermifugo) { this.vermifugo = vermifugo; }
    public String getVencimentoVermifugo() { return vencimentoVermifugo; }
    public void setVencimentoVermifugo(String vencimentoVermifugo) { this.vencimentoVermifugo = vencimentoVermifugo; }
    public String getControlePraga() { return controlePraga; }
    public void setControlePraga(String controlePraga) { this.controlePraga = controlePraga; }
    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }
}