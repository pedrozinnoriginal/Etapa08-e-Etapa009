package Etapa08.Etapa08ProjetoIntegrador.controllers;

import Etapa08.Etapa08ProjetoIntegrador.models.Tutor;
import Etapa08.Etapa08ProjetoIntegrador.repositories.TutorRepository;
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
@RequestMapping("/tutor")
public class TutorController {

    @Autowired
    private TutorRepository repository;

    @GetMapping
    public String listar(@RequestParam(name = "nomePesquisa", required = false) String nomePesquisa, Model model) {
        List<Tutor> listaTutores;
        Tutor tutorForm = new Tutor(); // Objeto vazio por padrão

        if (nomePesquisa != null && !nomePesquisa.trim().isEmpty()) {
            listaTutores = repository.findByNomeTutorContainingIgnoreCase(nomePesquisa);
            model.addAttribute("nomePesquisa", nomePesquisa);

            // Ajuste: Se encontrou alguém, coloca o primeiro da lista nos campos de cima
            if (!listaTutores.isEmpty()) {
                tutorForm = listaTutores.get(0);
            }
        } else {
            listaTutores = repository.findAll();
        }

        model.addAttribute("tutores", listaTutores);
        model.addAttribute("tutor", tutorForm); // Envia o tutor encontrado para os campos
        return "cadastro-tutor";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Tutor tutor) {
        repository.save(tutor);
        return "redirect:/tutor";
    }
}
