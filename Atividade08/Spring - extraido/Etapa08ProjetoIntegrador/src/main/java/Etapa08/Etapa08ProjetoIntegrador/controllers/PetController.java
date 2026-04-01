package Etapa08.Etapa08ProjetoIntegrador.controllers;

import Etapa08.Etapa08ProjetoIntegrador.models.Pet;
import Etapa08.Etapa08ProjetoIntegrador.repositories.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 *
 * @author Pedro
 */
@Controller
@RequestMapping("/pet")
public class PetController {

    @Autowired
    private PetRepository repository;

    // AJUSTE: Removido o "/pet" daqui, pois já existe no RequestMapping acima
    @GetMapping
    public String listarPets(@RequestParam(name = "nomePesquisa", required = false) String nomePesquisa, Model model) {
        List<Pet> listaPets;
        Pet petForm = new Pet();

        if (nomePesquisa != null && !nomePesquisa.trim().isEmpty()) {
            listaPets = repository.findByNomeContainingIgnoreCase(nomePesquisa);
            model.addAttribute("nomePesquisa", nomePesquisa);

            if (!listaPets.isEmpty()) {
                petForm = listaPets.get(0);
            }
        } else {
            listaPets = repository.findAll();
        }

        model.addAttribute("pets", listaPets);
        model.addAttribute("pet", petForm);
        return "cadastro-pet";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Pet pet) {
        repository.save(pet);
        return "redirect:/pet";
    }
}
