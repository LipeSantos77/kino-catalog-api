package com.luizfilipe.kino.service;

import com.luizfilipe.kino.dto.AvaliacaoRequestDTO;
import com.luizfilipe.kino.dto.AvaliacaoResponseDTO;
import com.luizfilipe.kino.model.Avaliacao;
import com.luizfilipe.kino.model.Filme;
import com.luizfilipe.kino.model.Usuario;
import com.luizfilipe.kino.repository.AvaliacaoRepository;
import com.luizfilipe.kino.repository.FilmeRepository;
import com.luizfilipe.kino.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AvaliacaoService {

    private final AvaliacaoRepository avaliacaoRepository;
    private final UsuarioRepository usuarioRepository;
    private final FilmeRepository filmeRepository;

    public AvaliacaoResponseDTO criar(AvaliacaoRequestDTO dto) {
        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com id: " + dto.getUsuarioId()));

        Filme filme = filmeRepository.findById(dto.getFilmeId())
                .orElseThrow(() -> new RuntimeException("Filme não encontrado com id: " + dto.getFilmeId()));

        Avaliacao avaliacao = Avaliacao.builder()
                .nota(dto.getNota())
                .comentario(dto.getComentario())
                .usuario(usuario)
                .filme(filme)
                .build();

        return toResponse(avaliacaoRepository.save(avaliacao));
    }

    public List<AvaliacaoResponseDTO> listarPorFilme(Long filmeId) {
        return avaliacaoRepository.findByFilmeId(filmeId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<AvaliacaoResponseDTO> listarPorUsuario(Long usuarioId) {
        return avaliacaoRepository.findByUsuarioId(usuarioId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public void deletar(Long id) {
        if (!avaliacaoRepository.existsById(id)) {
            throw new RuntimeException("Avaliação não encontrada com id: " + id);
        }
        avaliacaoRepository.deleteById(id);
    }

    private AvaliacaoResponseDTO toResponse(Avaliacao avaliacao) {
        return AvaliacaoResponseDTO.builder()
                .id(avaliacao.getId())
                .nota(avaliacao.getNota())
                .comentario(avaliacao.getComentario())
                .nomeUsuario(avaliacao.getUsuario().getNome())
                .tituloFilme(avaliacao.getFilme().getTitulo())
                .build();
    }
}