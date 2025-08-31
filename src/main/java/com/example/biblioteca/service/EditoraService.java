package com.example.biblioteca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.biblioteca.model.Editora;
import com.example.biblioteca.repository.EditoraRepository;

@Service
public class EditoraService {
    private final EditoraRepository editoraRepository;

    public EditoraService(EditoraRepository editoraRepository) {
        this.editoraRepository = editoraRepository;
    }

    public List<Editora> listarTodos() {
        return editoraRepository.findAll();
    }

    public Editora salvar(Editora editora) {
        return editoraRepository.save(editora);
    }

    public void excluir(Long id) {
        editoraRepository.deleteById(id);
    }
}
