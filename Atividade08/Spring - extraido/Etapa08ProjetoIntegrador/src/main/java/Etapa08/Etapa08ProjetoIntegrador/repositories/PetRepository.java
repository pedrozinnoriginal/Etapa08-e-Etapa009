package Etapa08.Etapa08ProjetoIntegrador.repositories;

import Etapa08.Etapa08ProjetoIntegrador.models.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 *
 * @author Pedro
 */
// PetRepository.java
@Repository
public interface PetRepository extends JpaRepository<Pet, Long> {

    // Método novo que permite pesquisar pets cujo nome CONTENHA a string digitada, ignorando maiúsculas/minúsculas.
    // O Spring Data JPA gera o SQL automaticamente: "SELECT * FROM cadastropet WHERE nome LIKE %...%"
    List<Pet> findByNomeContainingIgnoreCase(String nome);
}
