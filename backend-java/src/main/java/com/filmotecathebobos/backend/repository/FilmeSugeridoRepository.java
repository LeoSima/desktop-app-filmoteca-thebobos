package com.filmotecathebobos.backend.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.filmotecathebobos.backend.entity.FilmeSugerido;

@Repository
public interface FilmeSugeridoRepository extends JpaRepository<FilmeSugerido, Long> {

    @Query("SELECT f FROM FilmeSugerido f WHERE LOWER(f.nomeFilme) LIKE LOWER(CONCAT('%', :nome, '%'))")
    Page<FilmeSugerido> findByNomeFilmeContainingIgnoreCase(@Param("nome") String nome, Pageable pageable);
}
