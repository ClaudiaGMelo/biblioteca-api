package com.example.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.biblioteca.model.Genero;

public interface GeneroRepository extends JpaRepository<Genero, Long> {}
