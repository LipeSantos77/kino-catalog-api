package com.luizfilipe.kino.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class FilmeRequestDTO {

    @NotBlank(message = "Título é obrigatório")
    private String titulo;

    private String sinopse;
    private Integer anoLancamento;
    private String genero;
    private String posterUrl;
    private Long tmdbId;
    private Long diretorId;
}