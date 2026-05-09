package com.luizfilipe.kino.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private String email;

    // Relacionamento 1:N com Avaliacao
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private List<Avaliacao> avaliacoes;

    // Relacionamento 1:N com ListaDesejos
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private List<ListaDesejos> listaDesejos;
}