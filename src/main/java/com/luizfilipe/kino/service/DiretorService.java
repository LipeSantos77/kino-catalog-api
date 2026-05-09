package com.luizfilipe.kino.service;

import com.luizfilipe.kino.dto.DiretorRequestDTO;
import com.luizfilipe.kino.dto.DiretorResponseDTO;
import com.luizfilipe.kino.model.Diretor;
import com.luizfilipe.kino.repository.DiretorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DiretorService {

    private final DiretorRepository diretorRepository;

    public DiretorResponseDTO criar(DiretorRequestDTO dto) {
        Diretor diretor = Diretor.builder()
                .nome(dto.getNome())
                .nacionalidade(dto.getNacionalidade())
                .anoNascimento(dto.getAnoNascimento())
                .tmdbId(dto.getTmdbId())
                .build();

        return toResponse(diretorRepository.save(diretor));
    }

    public List<DiretorResponseDTO> listarTodos() {
        return diretorRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public DiretorResponseDTO buscarPorId(Long id) {
        Diretor diretor = diretorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Diretor não encontrado com id: " + id));
        return toResponse(diretor);
    }

    public DiretorResponseDTO atualizar(Long id, DiretorRequestDTO dto) {
        Diretor diretor = diretorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Diretor não encontrado com id: " + id));

        diretor.setNome(dto.getNome());
        diretor.setNacionalidade(dto.getNacionalidade());
        diretor.setAnoNascimento(dto.getAnoNascimento());
        diretor.setTmdbId(dto.getTmdbId());

        return toResponse(diretorRepository.save(diretor));
    }

    public void deletar(Long id) {
        if (!diretorRepository.existsById(id)) {
            throw new RuntimeException("Diretor não encontrado com id: " + id);
        }
        diretorRepository.deleteById(id);
    }

    // Converte entidade pra DTO de resposta
    private DiretorResponseDTO toResponse(Diretor diretor) {
        return DiretorResponseDTO.builder()
                .id(diretor.getId())
                .nome(diretor.getNome())
                .nacionalidade(diretor.getNacionalidade())
                .anoNascimento(diretor.getAnoNascimento())
                .tmdbId(diretor.getTmdbId())
                .build();
    }
}