package com.filmotecathebobos.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.filmotecathebobos.backend.entity.FilmeSugerido;

@Repository
public interface FilmeSugeridoRepository extends JpaRepository<FilmeSugerido, Long> {

}
