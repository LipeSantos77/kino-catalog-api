package com.luizfilipe.kino.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class TmdbClient {

    private final RestTemplate restTemplate;

    @Value("${tmdb.api.key}")
    private String apiKey;

    @Value("${tmdb.api.base-url}")
    private String baseUrl;

    // Busca filmes pelo título
    public List<Map> buscarFilmesPorTitulo(String titulo) {
        try {
            String url = baseUrl + "/search/movie?api_key=" + apiKey + "&query=" + titulo + "&language=pt-BR";
            Map response = restTemplate.getForObject(url, Map.class);

            if (response != null && response.containsKey("results")) {
                return (List<Map>) response.get("results");
            }
        } catch (Exception e) {
            log.error("Erro ao buscar filmes na TMDB: {}", e.getMessage());
        }
        return Collections.emptyList();
    }

    // Busca detalhes de um filme pelo ID da TMDB
    public Map buscarDetalhesFilme(Long tmdbId) {
        try {
            String url = baseUrl + "/movie/" + tmdbId + "?api_key=" + apiKey + "&language=pt-BR";
            return restTemplate.getForObject(url, Map.class);
        } catch (Exception e) {
            log.error("Erro ao buscar detalhes do filme {}: {}", tmdbId, e.getMessage());
        }
        return Collections.emptyMap();
    }

    // Busca diretor do filme pelos créditos
    public Map buscarDiretorDoFilme(Long tmdbId) {
        try {
            String url = baseUrl + "/movie/" + tmdbId + "/credits?api_key=" + apiKey;
            Map response = restTemplate.getForObject(url, Map.class);

            if (response != null && response.containsKey("crew")) {
                List<Map> crew = (List<Map>) response.get("crew");

                // Filtra pelo cargo de diretor
                return crew.stream()
                        .filter(membro -> "Director".equals(membro.get("job")))
                        .findFirst()
                        .orElse(Collections.emptyMap());
            }
        } catch (Exception e) {
            log.error("Erro ao buscar diretor do filme {}: {}", tmdbId, e.getMessage());
        }
        return Collections.emptyMap();
    }

    // Busca filmes populares
    public List<Map> buscarFilmesPopulares() {
        try {
            String url = baseUrl + "/movie/popular?api_key=" + apiKey + "&language=pt-BR";
            Map response = restTemplate.getForObject(url, Map.class);

            if (response != null && response.containsKey("results")) {
                return (List<Map>) response.get("results");
            }
        } catch (Exception e) {
            log.error("Erro ao buscar filmes populares na TMDB: {}", e.getMessage());
        }
        return Collections.emptyList();
    }
}