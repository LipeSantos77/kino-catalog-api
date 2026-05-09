package com.luizfilipe.kino.dto;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DiretorResponseDTO {

    private Long id;
    private String nome;
    private String nacionalidade;
    private Integer anoNascimento;
    private Long tmdbId;
}