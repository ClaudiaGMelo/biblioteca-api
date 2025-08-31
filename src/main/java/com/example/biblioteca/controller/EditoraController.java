package com.example.biblioteca.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.biblioteca.model.Editora;
import com.example.biblioteca.service.EditoraService;

@Controller
@RequestMapping("/editoras")
public class EditoraController {

    private final EditoraService editoraService;

    public EditoraController(EditoraService editoraService) {
        this.editoraService = editoraService;
    }

    // Listagem de editoras
    @GetMapping
    public String listarEditoras(Model model) {
        model.addAttribute("editoras", editoraService.listarTodos());
        return "editoras"; // corresponde ao editoras.html
    }

    // Formulário para nova editora
    @GetMapping("/nova")
    public String novaEditora(Model model) {
        model.addAttribute("editora", new Editora());
        return "editora-form";
    }

    // Salvar editora (cadastro/edição)
    @PostMapping("/salvar")
    public String salvarEditora(@ModelAttribute Editora editora) {
        editoraService.salvar(editora);
        return "redirect:/editoras";
    }

    // Excluir editora
    @GetMapping("/excluir/{id}")
    public String excluirEditora(@PathVariable Long id) {
        editoraService.excluir(id);
        return "redirect:/editoras";
    }
}
