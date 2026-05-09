package com.luizfilipe.kino.repository;

import com.luizfilipe.kino.model.Diretor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface DiretorRepository extends JpaRepository<Diretor, Long> {

    Optional<Diretor> findByTmdbId(Long tmdbId);
}