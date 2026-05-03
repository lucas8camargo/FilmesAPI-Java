package com.example.filmesapi.service;

import com.example.filmesapi.model.Filme;
import com.example.filmesapi.repository.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Camada de serviço — centraliza a lógica de negócio.
 * No projeto .NET original, essa lógica ficava diretamente no Controller.
 * Separar em Service é uma boa prática no ecossistema Spring.
 */
@Service
public class FilmeService {

    @Autowired
    private FilmeRepository filmeRepository;

    /**
     * Lista todos os filmes cadastrados.
     * Equivalente a: _context.Filmes.ToListAsync()
     */
    public List<Filme> listarTodos() {
        return filmeRepository.findAll();
    }

    /**
     * Busca um filme pelo ID.
     * Equivalente a: _context.Filmes.FindAsync(id)
     */
    public Optional<Filme> buscarPorId(Long id) {
        return filmeRepository.findById(id);
    }

    /**
     * Cadastra um novo filme.
     * O campo dataCriacao é preenchido automaticamente pelo @PrePersist no model.
     * Equivalente a: _context.Filmes.Add(filme) + _context.SaveChangesAsync()
     */
    public Filme cadastrar(Filme filme) {
        return filmeRepository.save(filme);
    }

    /**
     * Atualiza um filme existente pelo ID.
     * Equivalente ao PUT do .NET com verificação de existência.
     */
    public Optional<Filme> atualizar(Long id, Filme filmeAtualizado) {
        return filmeRepository.findById(id).map(filmeExistente -> {
            filmeExistente.setTitulo(filmeAtualizado.getTitulo());
            filmeExistente.setDiretor(filmeAtualizado.getDiretor());
            filmeExistente.setAnoLancamento(filmeAtualizado.getAnoLancamento());
            // dataCriacao não é atualizada (updatable = false no mapeamento)
            return filmeRepository.save(filmeExistente);
        });
    }

    /**
     * Remove um filme pelo ID.
     * Equivalente a: _context.Filmes.Remove(filme) + _context.SaveChangesAsync()
     */
    public boolean deletar(Long id) {
        if (filmeRepository.existsById(id)) {
            filmeRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
