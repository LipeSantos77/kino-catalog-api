package com.luizfilipe.kino.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ListaDesejosRequestDTO {

    @NotNull(message = "Usuário é obrigatório")
    private Long usuarioId;

    @NotNull(message = "Filme é obrigatório")
    private Long filmeId;
}