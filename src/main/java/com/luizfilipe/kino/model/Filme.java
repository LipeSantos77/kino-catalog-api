package com.luizfilipe.kino.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "filmes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Filme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(length = 2000)
    private String sinopse;

    private Integer anoParceiro;

    private String genero;

    private String posterUrl;

    //id do filme na TMDB (para evitar duplicatas)
    private Long tmdbId;

    //relacionamento N:1 com diretor , varios filmes podem ser dirigidos por um diretor
    @ManyToOne
    @JoinColumn(name = "diretor_id")
    private Diretor diretor;

    //relacionamento 1:N com avaliacao , um filme pode ter diversas avaliacoes
    @OneToMany(mappedBy = "filme", cascade = CascadeType.ALL)
    private List<Avaliacao> avaliacoes;
}