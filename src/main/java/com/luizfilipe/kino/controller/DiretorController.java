package com.luizfilipe.kino.controller;

import com.luizfilipe.kino.dto.DiretorRequestDTO;
import com.luizfilipe.kino.dto.DiretorResponseDTO;
import com.luizfilipe.kino.service.DiretorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/diretores")
@RequiredArgsConstructor
@Tag(name = "Diretores", description = "Gerenciamento de diretores")
public class DiretorController {

    private final DiretorService diretorService;

    @PostMapping
    @Operation(summary = "Cadastrar novo diretor")
    public ResponseEntity<DiretorResponseDTO> criar(@Valid @RequestBody DiretorRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(diretorService.criar(dto));
    }

    @GetMapping
    @Operation(summary = "Listar todos os diretores")
    public ResponseEntity<List<DiretorResponseDTO>> listarTodos() {
        return ResponseEntity.ok(diretorService.listarTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar diretor por ID")
    public ResponseEntity<DiretorResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(diretorService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar diretor")
    public ResponseEntity<DiretorResponseDTO> atualizar(@PathVariable Long id,
            @Valid @RequestBody DiretorRequestDTO dto) {
        return ResponseEntity.ok(diretorService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar diretor")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        diretorService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}