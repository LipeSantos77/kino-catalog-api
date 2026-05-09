package com.luizfilipe.kino.controller;

import com.luizfilipe.kino.dto.ListaDesejosRequestDTO;
import com.luizfilipe.kino.dto.ListaDesejosResponseDTO;
import com.luizfilipe.kino.service.ListaDesejosService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lista-desejos")
@RequiredArgsConstructor
@Tag(name = "Lista de Desejos", description = "Gerenciamento da lista de desejos")
public class ListaDesejosController {

    private final ListaDesejosService listaDesejosService;

    @PostMapping
    @Operation(summary = "Adicionar filme à lista de desejos")
    public ResponseEntity<ListaDesejosResponseDTO> adicionar(@Valid @RequestBody ListaDesejosRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(listaDesejosService.adicionar(dto));
    }

    @GetMapping("/usuario/{usuarioId}")
    @Operation(summary = "Listar filmes na lista de desejos do usuário")
    public ResponseEntity<List<ListaDesejosResponseDTO>> listarPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(listaDesejosService.listarPorUsuario(usuarioId));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remover filme da lista de desejos")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        listaDesejosService.remover(id);
        return ResponseEntity.noContent().build();
    }
}