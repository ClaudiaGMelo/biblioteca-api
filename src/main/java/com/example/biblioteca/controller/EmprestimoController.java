package com.example.biblioteca.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.biblioteca.model.Emprestimo;
import com.example.biblioteca.service.EmprestimoService;

@Controller
@RequestMapping("/emprestimos")
public class EmprestimoController {

    private final EmprestimoService emprestimoService;

    public EmprestimoController(EmprestimoService emprestimoService) {
        this.emprestimoService = emprestimoService;
    }

    // Listagem de empréstimos
    @GetMapping
    public String listarEmprestimos(Model model) {
        model.addAttribute("emprestimos", emprestimoService.listarTodos());
        return "emprestimos"; // corresponde ao emprestimos.html
    }

    // Formulário para novo empréstimo
    @GetMapping("/novo")
    public String novoEmprestimo(Model model) {
        model.addAttribute("emprestimo", new Emprestimo());
        return "emprestimo-form";
    }

    // Salvar empréstimo (cadastro/edição)
    @PostMapping("/salvar")
    public String salvarEmprestimo(@ModelAttribute Emprestimo emprestimo) {
        emprestimoService.salvar(emprestimo);
        return "redirect:/emprestimos";
    }

    // Excluir empréstimo
    @GetMapping("/excluir/{id}")
    public String excluirEmprestimo(@PathVariable Long id) {
        emprestimoService.excluir(id);
        return "redirect:/emprestimos";
    }
}
