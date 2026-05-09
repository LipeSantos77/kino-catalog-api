package com.luizfilipe.kino.dto;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AvaliacaoResponseDTO {

    private Long id;
    private Integer nota;
    private String comentario;
    private String nomeUsuario;
    private String tituloFilme;
}