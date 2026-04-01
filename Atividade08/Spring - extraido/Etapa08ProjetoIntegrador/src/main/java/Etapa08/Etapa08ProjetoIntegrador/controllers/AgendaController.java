package Etapa08.Etapa08ProjetoIntegrador.controllers;

import Etapa08.Etapa08ProjetoIntegrador.models.Agenda;
import Etapa08.Etapa08ProjetoIntegrador.repositories.AgendaRepository;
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
@RequestMapping("/agenda")
public class AgendaController {

    @Autowired
    private AgendaRepository repository;

    @GetMapping
    public String listar(Model model) {
        // Buscamos a lista para preencher a tabela
        List<Agenda> listaAgendas = repository.findAll();
        model.addAttribute("agendas", listaAgendas);

        // Objeto vazio para o formulário de cadastro não dar erro
        model.addAttribute("agenda", new Agenda());
        return "cadastro-agenda";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Agenda agenda) {
        repository.save(agenda);
        return "redirect:/agenda";
    }
}
