package com.example.biblioteca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.biblioteca.model.Genero;
import com.example.biblioteca.repository.GeneroRepository;

@Service
public class GeneroService {
    private final GeneroRepository generoRepository;

    public GeneroService(GeneroRepository generoRepository) {
        this.generoRepository = generoRepository;
    }

    public List<Genero> listarTodos() {
        return generoRepository.findAll();
    }

    public Genero salvar(Genero genero) {
        return generoRepository.save(genero);
    }

    public void excluir(Long id) {
        generoRepository.deleteById(id);
    }
}
