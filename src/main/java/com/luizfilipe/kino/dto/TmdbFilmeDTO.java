package com.luizfilipe.kino.dto;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TmdbFilmeDTO {

    private Long tmdbId;
    private String titulo;
    private String sinopse;
    private String dataLancamento;
    private String posterUrl;
    private Double notaTmdb;
    private String nomeDiretor;
}