package com.luizfilipe.kino.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DiretorRequestDTO {

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    private String nacionalidade;
    private Integer anoNascimento;
    private Long tmdbId;
}