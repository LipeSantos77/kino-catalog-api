package com.luizfilipe.kino.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "diretores")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Diretor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    private String nacionalidade;

    private Integer anoNascimento;

//id do diretor na TMDB pra não deixar salvar mais de um
    private Long tmdbId;
}