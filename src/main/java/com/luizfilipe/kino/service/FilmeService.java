package com.luizfilipe.kino.service;

import com.luizfilipe.kino.client.TmdbClient;
import com.luizfilipe.kino.dto.FilmeRequestDTO;
import com.luizfilipe.kino.dto.FilmeResponseDTO;
import com.luizfilipe.kino.dto.TmdbFilmeDTO;
import com.luizfilipe.kino.model.Diretor;
import com.luizfilipe.kino.model.Filme;
import com.luizfilipe.kino.repository.AvaliacaoRepository;
import com.luizfilipe.kino.repository.DiretorRepository;
import com.luizfilipe.kino.repository.FilmeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.ArrayList;

@Slf4j
@Service
@RequiredArgsConstructor
public class FilmeService {

    private final FilmeRepository filmeRepository;
    private final DiretorRepository diretorRepository;
    private final AvaliacaoRepository avaliacaoRepository;
    private final TmdbClient tmdbClient;

    public FilmeResponseDTO criar(FilmeRequestDTO dto) {
        Diretor diretor = null;
        if (dto.getDiretorId() != null) {
            diretor = diretorRepository.findById(dto.getDiretorId())
                    .orElseThrow(() -> new RuntimeException("Diretor não encontrado com id: " + dto.getDiretorId()));
        }

        Filme filme = Filme.builder()
                .titulo(dto.getTitulo())
                .sinopse(dto.getSinopse())
                .anoParceiro(dto.getAnoLancamento())
                .genero(dto.getGenero())
                .posterUrl(dto.getPosterUrl())
                .tmdbId(dto.getTmdbId())
                .diretor(diretor)
                .build();

        return toResponse(filmeRepository.save(filme));
    }

    public List<FilmeResponseDTO> listarTodos() {
        return filmeRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public FilmeResponseDTO buscarPorId(Long id) {
        Filme filme = filmeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Filme não encontrado com id: " + id));
        return toResponse(filme);
    }

    public List<FilmeResponseDTO> buscarPorTitulo(String titulo) {
        return filmeRepository.findByTituloContainingIgnoreCase(titulo)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public FilmeResponseDTO atualizar(Long id, FilmeRequestDTO dto) {
        Filme filme = filmeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Filme não encontrado com id: " + id));

        Diretor diretor = null;
        if (dto.getDiretorId() != null) {
            diretor = diretorRepository.findById(dto.getDiretorId())
                    .orElseThrow(() -> new RuntimeException("Diretor não encontrado com id: " + dto.getDiretorId()));
        }

        filme.setTitulo(dto.getTitulo());
        filme.setSinopse(dto.getSinopse());
        filme.setAnoParceiro(dto.getAnoLancamento());
        filme.setGenero(dto.getGenero());
        filme.setPosterUrl(dto.getPosterUrl());
        filme.setTmdbId(dto.getTmdbId());
        filme.setDiretor(diretor);

        return toResponse(filmeRepository.save(filme));
    }

    public void deletar(Long id) {
        if (!filmeRepository.existsById(id)) {
            throw new RuntimeException("Filme não encontrado com id: " + id);
        }
        filmeRepository.deleteById(id);
    }

    // Busca na TMDB e salva no banco local
    public FilmeResponseDTO importarDaTmdb(Long tmdbId) {
        // Verifica se já existe no banco
        return filmeRepository.findByTmdbId(tmdbId).map(this::toResponse).orElseGet(() -> {
            Map detalhes = tmdbClient.buscarDetalhesFilme(tmdbId);

            // TMDB retorna {"success":false} quando o ID não existe ou é inválido
            if (detalhes == null || detalhes.isEmpty() || Boolean.FALSE.equals(detalhes.get("success")) && detalhes.containsKey("status_code")) {
                throw new RuntimeException("Filme não encontrado na TMDB com id: " + tmdbId);
            }

            // Título é obrigatório — se não vier, rejeita
            if (detalhes.get("title") == null && detalhes.get("original_title") == null) {
                throw new RuntimeException("Resposta inválida da TMDB para o id: " + tmdbId);
            }

            // Diretor
            Diretor diretor = null;
            try {
                Map diretorMap = tmdbClient.buscarDiretorDoFilme(tmdbId);
                if (diretorMap != null && !diretorMap.isEmpty() && diretorMap.get("id") != null) {
                    Long diretorTmdbId = Long.valueOf(diretorMap.get("id").toString());
                    String nomeDiretor = diretorMap.get("name") != null ? diretorMap.get("name").toString() : "Desconhecido";
                    String finalNome = nomeDiretor;
                    diretor = diretorRepository.findByTmdbId(diretorTmdbId).orElseGet(() ->
                        diretorRepository.save(Diretor.builder().nome(finalNome).tmdbId(diretorTmdbId).build())
                    );
                }
            } catch (Exception e) {
                log.warn("Não foi possível buscar diretor para tmdbId {}: {}", tmdbId, e.getMessage());
            }

            // Gêneros
            String genero = "";
            try {
                Object genresObj = detalhes.get("genres");
                if (genresObj instanceof List) {
                    genero = ((List<Map>) genresObj).stream()
                            .map(g -> g.get("name") != null ? g.get("name").toString() : "")
                            .filter(name -> !name.isEmpty())
                            .collect(Collectors.joining(", "));
                }
            } catch (Exception e) {
                genero = "";
            }

            // Poster
            String posterPath = null;
            try {
                if (detalhes.get("poster_path") != null) {
                    posterPath = "https://image.tmdb.org/t/p/w500" + detalhes.get("poster_path").toString();
                }
            } catch (Exception e) { /* sem poster */ }

            // Título
            String titulo = "Sem título";
            if (detalhes.get("title") != null) titulo = detalhes.get("title").toString();
            else if (detalhes.get("original_title") != null) titulo = detalhes.get("original_title").toString();

            // Sinopse — trunca para evitar estouro do campo no banco
            String sinopse = detalhes.get("overview") != null ? detalhes.get("overview").toString() : "";
            if (sinopse.length() > 1900) sinopse = sinopse.substring(0, 1900) + "...";

            Diretor diretorFinal = diretor;
            Filme filme = Filme.builder()
                    .titulo(titulo)
                    .sinopse(sinopse)
                    .genero(genero)
                    .posterUrl(posterPath)
                    .tmdbId(tmdbId)
                    .diretor(diretorFinal)
                    .build();

            return toResponse(filmeRepository.save(filme));
        });
    }

    // Busca filmes populares na TMDB sem salvar
    public List<TmdbFilmeDTO> listarPopularesTmdb() {
        return tmdbClient.buscarFilmesPopulares()
                .stream()
                .map(m -> TmdbFilmeDTO.builder()
                        .tmdbId(Long.valueOf(m.get("id").toString()))
                        .titulo(m.get("title").toString())
                        .sinopse(m.get("overview") != null ? m.get("overview").toString() : "")
                        .posterUrl(m.get("poster_path") != null
                                ? "https://image.tmdb.org/t/p/w500" + m.get("poster_path")
                                : null)
                        .notaTmdb(m.get("vote_average") != null
                                ? Double.valueOf(m.get("vote_average").toString())
                                : null)
                        .build())
                .collect(Collectors.toList());
    }

    private FilmeResponseDTO toResponse(Filme filme) {
        // Calcula média das avaliações
        List<com.luizfilipe.kino.model.Avaliacao> avaliacoes = avaliacaoRepository.findByFilmeId(filme.getId());
        Double media = avaliacoes.isEmpty() ? null
                : avaliacoes.stream().mapToInt(a -> a.getNota()).average().orElse(0);

        return FilmeResponseDTO.builder()
                .id(filme.getId())
                .titulo(filme.getTitulo())
                .sinopse(filme.getSinopse())
                .anoLancamento(filme.getAnoParceiro())
                .genero(filme.getGenero())
                .posterUrl(filme.getPosterUrl())
                .tmdbId(filme.getTmdbId())
                .nomeDiretor(filme.getDiretor() != null ? filme.getDiretor().getNome() : null)
                .mediaAvaliacoes(media)
                .build();
    }
}