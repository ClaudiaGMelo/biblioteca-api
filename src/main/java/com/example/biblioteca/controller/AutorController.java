package com.example.biblioteca.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.biblioteca.model.Autor;
import com.example.biblioteca.service.AutorService;

@Controller
@RequestMapping("/autores")
public class AutorController {

    private final AutorService autorService;

    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    // Listagem de autores
    @GetMapping
    public String listarAutores(Model model) {
        model.addAttribute("autores", autorService.listarTodos());
        return "autores"; // corresponde ao autores.html
    }

    // Formulário para novo autor
    @GetMapping("/novo")
    public String novoAutor(Model model) {
        model.addAttribute("autor", new Autor());
        return "autor-form";
    }

    // Salvar autor (cadastro/edição)
    @PostMapping("/salvar")
    public String salvarAutor(@ModelAttribute Autor autor) {
        autorService.salvar(autor);
        return "redirect:/autores";
    }

    // Excluir autor
    @GetMapping("/excluir/{id}")
    public String excluirAutor(@PathVariable Long id) {
        autorService.excluir(id);
        return "redirect:/autores";
    }
}
