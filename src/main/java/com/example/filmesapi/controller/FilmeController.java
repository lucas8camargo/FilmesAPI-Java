package com.example.filmesapi.controller;

import com.example.filmesapi.model.Filme;
import com.example.filmesapi.service.FilmeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller principal — equivalente ao FilmesController do ASP.NET Core.
 * Mantém os mesmos endpoints: GET /api/filmes, GET /api/filmes/{id},
 * POST /api/filmes, PUT /api/filmes/{id}, DELETE /api/filmes/{id}
 */
@RestController
@RequestMapping("/api/filmes")
@Tag(name = "Filmes", description = "Operações de CRUD para o catálogo de filmes")
public class FilmeController {

    @Autowired
    private FilmeService filmeService;

    // =============================================
    // GET /api/filmes — Lista todos os filmes
    // =============================================
    @GetMapping
    @Operation(summary = "Lista todos os filmes", description = "Retorna todos os filmes cadastrados no banco de dados")
    @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
    public ResponseEntity<List<Filme>> listarTodos() {
        return ResponseEntity.ok(filmeService.listarTodos());
    }

    // =============================================
    // GET /api/filmes/{id} — Busca por ID
    // =============================================
    @GetMapping("/{id}")
    @Operation(summary = "Busca um filme por ID", description = "Retorna um único filme pelo seu identificador")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Filme encontrado"),
        @ApiResponse(responseCode = "404", description = "Filme não encontrado", content = @Content)
    })
    public ResponseEntity<Filme> buscarPorId(
            @Parameter(description = "ID do filme") @PathVariable Long id) {
        return filmeService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // =============================================
    // POST /api/filmes — Cadastra novo filme
    // =============================================
    @PostMapping
    @Operation(
        summary = "Cadastra um novo filme",
        description = "Cria um novo registro de filme. O campo `dataCriacao` é preenchido automaticamente com data e hora (sem segundos). O campo `anoLancamento` deve estar no formato `dd/MM/yyyy`."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Filme criado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content)
    })
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
        description = "Dados do filme a ser cadastrado",
        required = true,
        content = @Content(
            mediaType = "application/json",
            examples = @ExampleObject(value = """
                {
                  "titulo": "O Poderoso Chefão",
                  "diretor": "Francis Ford Coppola",
                  "anoLancamento": "24/03/1972"
                }
            """)
        )
    )
    public ResponseEntity<Filme> cadastrar(@Valid @RequestBody Filme filme) {
        Filme filmeSalvo = filmeService.cadastrar(filme);
        return ResponseEntity.status(HttpStatus.CREATED).body(filmeSalvo);
    }

    // =============================================
    // PUT /api/filmes/{id} — Atualiza filme
    // =============================================
    @PutMapping("/{id}")
    @Operation(summary = "Atualiza um filme existente", description = "Atualiza os dados de um filme pelo ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Filme atualizado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Filme não encontrado", content = @Content),
        @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content)
    })
    public ResponseEntity<Filme> atualizar(
            @Parameter(description = "ID do filme") @PathVariable Long id,
            @Valid @RequestBody Filme filme) {
        return filmeService.atualizar(id, filme)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // =============================================
    // DELETE /api/filmes/{id} — Remove filme
    // =============================================
    @DeleteMapping("/{id}")
    @Operation(summary = "Remove um filme", description = "Exclui um filme do catálogo pelo ID")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Filme removido com sucesso"),
        @ApiResponse(responseCode = "404", description = "Filme não encontrado", content = @Content)
    })
    public ResponseEntity<Void> deletar(
            @Parameter(description = "ID do filme") @PathVariable Long id) {
        if (filmeService.deletar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
