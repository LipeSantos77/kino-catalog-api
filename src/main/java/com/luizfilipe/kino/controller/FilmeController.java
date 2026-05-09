package com.luizfilipe.kino.controller;

import com.luizfilipe.kino.dto.FilmeRequestDTO;
import com.luizfilipe.kino.dto.FilmeResponseDTO;
import com.luizfilipe.kino.dto.TmdbFilmeDTO;
import com.luizfilipe.kino.service.FilmeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/filmes")
@RequiredArgsConstructor
@Tag(name = "Filmes", description = "Gerenciamento de filmes")
public class FilmeController {

    private final FilmeService filmeService;

    @PostMapping
    @Operation(summary = "Cadastrar novo filme manualmente")
    public ResponseEntity<FilmeResponseDTO> criar(@Valid @RequestBody FilmeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(filmeService.criar(dto));
    }

    @GetMapping
    @Operation(summary = "Listar todos os filmes")
    public ResponseEntity<List<FilmeResponseDTO>> listarTodos() {
        return ResponseEntity.ok(filmeService.listarTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar filme por ID")
    public ResponseEntity<FilmeResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(filmeService.buscarPorId(id));
    }

    @GetMapping("/buscar")
    @Operation(summary = "Buscar filmes por título no banco local")
    public ResponseEntity<List<FilmeResponseDTO>> buscarPorTitulo(@RequestParam String titulo) {
        return ResponseEntity.ok(filmeService.buscarPorTitulo(titulo));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar filme")
    public ResponseEntity<FilmeResponseDTO> atualizar(@PathVariable Long id,
            @Valid @RequestBody FilmeRequestDTO dto) {
        return ResponseEntity.ok(filmeService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar filme")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        filmeService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    // ← Endpoints de integração com a TMDB
    @PostMapping("/importar/{tmdbId}")
    @Operation(summary = "Importar filme da TMDB e salvar no banco local")
    public ResponseEntity<?> importarDaTmdb(@PathVariable Long tmdbId) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(filmeService.importarDaTmdb(tmdbId));
        } catch (Exception e) {
            String msg = e.getMessage() != null ? e.getMessage() : "Erro desconhecido";
            if (msg.contains("TMDB") || msg.contains("não encontrado")) {
                return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                        .body(Map.of("erro", "A TMDB não retornou dados válidos para o ID " + tmdbId + ". Tente outro filme."));
            }
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("erro", "Erro ao importar filme: " + msg));
        }
    }

    @GetMapping("/populares")
    @Operation(summary = "Listar filmes populares em tempo real da TMDB")
    public ResponseEntity<List<TmdbFilmeDTO>> listarPopulares() {
        return ResponseEntity.ok(filmeService.listarPopularesTmdb());
    }
}