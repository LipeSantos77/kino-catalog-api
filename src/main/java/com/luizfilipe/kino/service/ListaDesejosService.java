package com.luizfilipe.kino.service;

import com.luizfilipe.kino.dto.ListaDesejosRequestDTO;
import com.luizfilipe.kino.dto.ListaDesejosResponseDTO;
import com.luizfilipe.kino.model.Filme;
import com.luizfilipe.kino.model.ListaDesejos;
import com.luizfilipe.kino.model.Usuario;
import com.luizfilipe.kino.repository.FilmeRepository;
import com.luizfilipe.kino.repository.ListaDesejosRepository;
import com.luizfilipe.kino.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ListaDesejosService {

    private final ListaDesejosRepository listaDesejosRepository;
    private final UsuarioRepository usuarioRepository;
    private final FilmeRepository filmeRepository;

    public ListaDesejosResponseDTO adicionar(ListaDesejosRequestDTO dto) {
        if (listaDesejosRepository.existsByUsuarioIdAndFilmeId(dto.getUsuarioId(), dto.getFilmeId())) {
            throw new RuntimeException("Filme já está na lista de desejos!");
        }

        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com id: " + dto.getUsuarioId()));

        Filme filme = filmeRepository.findById(dto.getFilmeId())
                .orElseThrow(() -> new RuntimeException("Filme não encontrado com id: " + dto.getFilmeId()));

        ListaDesejos item = ListaDesejos.builder()
                .usuario(usuario)
                .filme(filme)
                .build();

        return toResponse(listaDesejosRepository.save(item));
    }

    public List<ListaDesejosResponseDTO> listarPorUsuario(Long usuarioId) {
        return listaDesejosRepository.findByUsuarioId(usuarioId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public void remover(Long id) {
        if (!listaDesejosRepository.existsById(id)) {
            throw new RuntimeException("Item não encontrado na lista de desejos com id: " + id);
        }
        listaDesejosRepository.deleteById(id);
    }

    private ListaDesejosResponseDTO toResponse(ListaDesejos item) {
        return ListaDesejosResponseDTO.builder()
                .id(item.getId())
                .nomeUsuario(item.getUsuario().getNome())
                .tituloFilme(item.getFilme().getTitulo())
                .posterUrl(item.getFilme().getPosterUrl())
                .build();
    }
}