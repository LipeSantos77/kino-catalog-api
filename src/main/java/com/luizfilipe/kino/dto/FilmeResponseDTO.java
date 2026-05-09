package com.luizfilipe.kino.dto;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FilmeResponseDTO {

    private Long id;
    private String titulo;
    private String sinopse;
    private Integer anoLancamento;
    private String genero;
    private String posterUrl;
    private Long tmdbId;
    private String nomeDiretor;
    private Double mediaAvaliacoes;
}