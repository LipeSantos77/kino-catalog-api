package com.luizfilipe.kino.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "lista_desejos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ListaDesejos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relacionamento N:1 com Usuario
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    // Relacionamento N:1 com Filme
    @ManyToOne
    @JoinColumn(name = "filme_id", nullable = false)
    private Filme filme;
}