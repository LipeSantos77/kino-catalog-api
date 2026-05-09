package com.luizfilipe.kino.controller;

import com.luizfilipe.kino.dto.AvaliacaoRequestDTO;
import com.luizfilipe.kino.dto.AvaliacaoResponseDTO;
import com.luizfilipe.kino.service.AvaliacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/avaliacoes")
@RequiredArgsConstructor
@Tag(name = "Avaliações", description = "Gerenciamento de avaliações")
public class AvaliacaoController {

    private final AvaliacaoService avaliacaoService;

    @PostMapping
    @Operation(summary = "Criar avaliação")
    public ResponseEntity<AvaliacaoResponseDTO> criar(@Valid @RequestBody AvaliacaoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(avaliacaoService.criar(dto));
    }

    @GetMapping("/filme/{filmeId}")
    @Operation(summary = "Listar avaliações de um filme")
    public ResponseEntity<List<AvaliacaoResponseDTO>> listarPorFilme(@PathVariable Long filmeId) {
        return ResponseEntity.ok(avaliacaoService.listarPorFilme(filmeId));
    }

    @GetMapping("/usuario/{usuarioId}")
    @Operation(summary = "Listar avaliações de um usuário")
    public ResponseEntity<List<AvaliacaoResponseDTO>> listarPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(avaliacaoService.listarPorUsuario(usuarioId));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar avaliação")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        avaliacaoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}