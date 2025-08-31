package com.example.biblioteca.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.biblioteca.model.Genero;
import com.example.biblioteca.service.GeneroService;

@Controller
@RequestMapping("/generos")
public class GeneroController {

    private final GeneroService generoService;

    public GeneroController(GeneroService generoService) {
        this.generoService = generoService;
    }

    // Listagem de gêneros
    @GetMapping
    public String listarGeneros(Model model) {
        model.addAttribute("generos", generoService.listarTodos());
        return "generos"; // corresponde ao generos.html
    }

    // Formulário para novo gênero
    @GetMapping("/novo")
    public String novoGenero(Model model) {
        model.addAttribute("genero", new Genero());
        return "genero-form";
    }

    // Salvar gênero (cadastro/edição)
    @PostMapping("/salvar")
    public String salvarGenero(@ModelAttribute Genero genero) {
        generoService.salvar(genero);
        return "redirect:/generos";
    }

    // Excluir gênero
    @GetMapping("/excluir/{id}")
    public String excluirGenero(@PathVariable Long id) {
        generoService.excluir(id);
        return "redirect:/generos";
    }
}
