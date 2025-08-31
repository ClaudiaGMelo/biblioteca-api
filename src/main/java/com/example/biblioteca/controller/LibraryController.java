package com.example.biblioteca.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.biblioteca.model.Autor;
import com.example.biblioteca.model.Livro;
import com.example.biblioteca.model.Usuario;
import com.example.biblioteca.repository.AutorRepository;
import com.example.biblioteca.repository.LivroRepository;
import com.example.biblioteca.repository.UsuarioRepository;

@RestController
public class LibraryController {

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;
    private final UsuarioRepository usuarioRepository;

    public LibraryController(LivroRepository livroRepository,
                             AutorRepository autorRepository,
                             UsuarioRepository usuarioRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping("/livros")
    public List<Livro> listarLivros() {
        return livroRepository.findAll();
    }

    @GetMapping("/autores")
    public List<Autor> listarAutores() {
        return autorRepository.findAll();
    }

    @GetMapping("/usuarios")
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }
}

