package Etapa08.Etapa08ProjetoIntegrador.repositories;

import Etapa08.Etapa08ProjetoIntegrador.models.Tutor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 *
 * @author Pedro
 */

@Repository
public interface TutorRepository extends JpaRepository<Tutor, Long> {
    
    // Método para permitir a busca pelo nome do tutor
    List<Tutor> findByNomeTutorContainingIgnoreCase(String nomeTutor);
}
