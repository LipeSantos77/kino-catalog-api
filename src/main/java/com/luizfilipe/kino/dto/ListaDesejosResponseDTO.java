package com.luizfilipe.kino.dto;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ListaDesejosResponseDTO {

    private Long id;
    private String nomeUsuario;
    private String tituloFilme;
    private String posterUrl;
}