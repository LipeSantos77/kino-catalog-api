package com.luizfilipe.kino.repository;

import com.luizfilipe.kino.model.Filme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface FilmeRepository extends JpaRepository<Filme, Long> {

    Optional<Filme> findByTmdbId(Long tmdbId);

    List<Filme> findByTituloContainingIgnoreCase(String titulo);

    List<Filme> findByGenero(String genero);
}