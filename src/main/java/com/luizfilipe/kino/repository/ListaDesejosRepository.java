package com.luizfilipe.kino.repository;

import com.luizfilipe.kino.model.ListaDesejos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ListaDesejosRepository extends JpaRepository<ListaDesejos, Long> {

    List<ListaDesejos> findByUsuarioId(Long usuarioId);

    boolean existsByUsuarioIdAndFilmeId(Long usuarioId, Long filmeId);
}