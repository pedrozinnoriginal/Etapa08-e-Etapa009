package Etapa08.Etapa08ProjetoIntegrador.repositories;

import Etapa08.Etapa08ProjetoIntegrador.models.Agenda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 *
 * @author Pedro
 */
// AgendaRepository.java

@Repository
public interface AgendaRepository extends JpaRepository<Agenda, Long> {
    
    // Método para a barra de pesquisa da Agenda
    List<Agenda> findByNomePetContainingIgnoreCase(String nomePet);
}