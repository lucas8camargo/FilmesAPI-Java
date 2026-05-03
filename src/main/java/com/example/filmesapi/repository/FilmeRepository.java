package com.example.filmesapi.repository;

import com.example.filmesapi.model.Filme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositório JPA — equivalente ao DbContext do Entity Framework Core.
 * O JpaRepository já fornece automaticamente:
 *   - findAll()       → equivalente a _context.Filmes.ToList()
 *   - findById(id)    → equivalente a _context.Filmes.FindAsync(id)
 *   - save(filme)     → equivalente a _context.Add() + SaveChangesAsync()
 *   - deleteById(id)  → equivalente a _context.Remove() + SaveChangesAsync()
 */
@Repository
public interface FilmeRepository extends JpaRepository<Filme, Long> {
    // Nenhum método adicional necessário para o CRUD básico
}
