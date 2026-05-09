package com.luizfilipe.kino.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "avaliacoes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Avaliacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer nota; // 1 a 10

    private String comentario;

    // Relacionamento N:1 com Usuario
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    // Relacionamento N:1 com Filme
    @ManyToOne
    @JoinColumn(name = "filme_id", nullable = false)
    private Filme filme;
}