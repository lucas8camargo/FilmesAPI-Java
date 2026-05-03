package com.example.filmesapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Entidade Filme - equivalente ao Model do .NET
 * Mapeada diretamente para a tabela no banco de dados (sem DTOs)
 */
@Entity
@Table(name = "filmes")
public class Filme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O título é obrigatório")
    @Column(nullable = false)
    private String titulo;

    @NotBlank(message = "O diretor é obrigatório")
    @Column(nullable = false)
    private String diretor;

    /**
     * Armazena apenas a data (sem hora) — equivalente ao DateOnly do .NET
     * Formato de entrada/saída: dd/MM/yyyy
     */
    @NotNull(message = "O ano de lançamento é obrigatório")
    @Column(name = "ano_lancamento", nullable = false)
    private LocalDate anoLancamento;

    /**
     * Preenchido automaticamente no momento da criação
     * Armazena data e hora sem segundos — equivalente ao comportamento do .NET
     */
    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;

    // Executado automaticamente antes de inserir no banco
    @PrePersist
    protected void onCreate() {
        // Remove os segundos, mantendo apenas data e hora (HH:mm)
        LocalDateTime now = LocalDateTime.now();
        this.dataCriacao = LocalDateTime.of(
            now.getYear(), now.getMonth(), now.getDayOfMonth(),
            now.getHour(), now.getMinute(), 0
        );
    }

    // =============================================
    // Getters e Setters
    // =============================================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public LocalDate getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(LocalDate anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}
